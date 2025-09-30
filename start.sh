#!/bin/bash
# ===============================
# start.sh - Launch backend + frontend and initialize DB (with dependency checks)
# ===============================

# ---------- CONFIG ----------
BACKEND_DIR="./backend"
FRONTEND_DIR="./frontend"
DB_NAME="notes_db"
DB_USER="postgres"
DB_PASS="postgres"
DB_HOST="localhost"
DB_PORT="5432"
SQL_FILE="./dump-notes_app-202509041318.sql"  # SQL dump file

# ---------- ERROR CHECK FUNCTION ----------
check_error() {
  if [ $? -ne 0 ]; then
    echo "❌ An error occurred. Exiting..."
    exit 1
  fi
}

# ---------- CHECK DEPENDENCIES ----------
echo "🔹 Checking dependencies..."
command -v psql >/dev/null 2>&1 || { echo "❌ psql not found. Install PostgreSQL client."; exit 1; }
command -v java >/dev/null 2>&1 || { echo "❌ Java not found. Install Java JDK."; exit 1; }
command -v mvn >/dev/null 2>&1 || { echo "❌ Maven not found. Install Maven."; exit 1; }
command -v node >/dev/null 2>&1 || { echo "❌ Node.js not found. Install Node.js."; exit 1; }
command -v npm >/dev/null 2>&1 || { echo "❌ npm not found. Install npm."; exit 1; }

# ---------- DROP AND CREATE DATABASE ----------
echo "🔹 Dropping and creating database..."
export PGPASSWORD=$DB_PASS
psql -h $DB_HOST -U $DB_USER -c "DROP DATABASE IF EXISTS $DB_NAME;"
check_error
psql -h $DB_HOST -U $DB_USER -c "CREATE DATABASE $DB_NAME;"
check_error

# ---------- RESTORE DATABASE FROM DUMP ----------
echo "🔹 Restoring database from dump..."
psql -h $DB_HOST -U $DB_USER -d $DB_NAME -f $SQL_FILE
check_error

# ---------- START BACKEND ----------
echo "🔹 Installing backend dependencies..."
cd $BACKEND_DIR || exit 1
mvn clean install
check_error

echo "🔹 Starting backend on port 8080..."
export $(cat $BACKEND_DIR/.env | xargs)
nohup mvn spring-boot:run > backend.log 2>&1 &
check_error
cd ..

# ---------- START FRONTEND ----------
echo "🔹 Installing frontend dependencies..."
cd $FRONTEND_DIR || exit 1
npm install
check_error

echo "🔹 Starting frontend on port 4200..."
nohup npm start > frontend.log 2>&1 &
check_error
cd ..

echo "✅ All done! Backend -> http://localhost:8080, Frontend -> http://localhost:4200"
