# ====== Build (Angular 18.2) ======
FROM node:20 AS build
WORKDIR /app

# Instala deps
COPY package*.json ./
RUN npm ci

# Copia el código y compila prod
COPY . .
# Fuerza salida plana para no depender de dist/<app>/browser
RUN npm run build -- --configuration=production --output-path=dist/app --base-href=/

# ====== Serve (Nginx) ======
FROM nginx:alpine

# Railway pasa $PORT en runtime; usamos envsubst para inyectarlo al conf
ENV PORT=8080
# Nginx leerá este template y lo traducimos en CMD con envsubst
COPY nginx.default.conf.template /etc/nginx/templates/default.conf.template

# Copiamos la build al root estático
COPY --from=build /app/dist/app/ /usr/share/nginx/html/

# Opcional: gzip básico
RUN echo "gzip on; gzip_types text/plain text/css application/javascript application/json image/svg+xml; gzip_min_length 1024;" \
    > /etc/nginx/conf.d/gzip.conf

# Arranque: resolvemos ${PORT} -> número real y lanzamos Nginx en foreground
CMD ["/bin/sh", "-c", "envsubst '$PORT' < /etc/nginx/templates/default.conf.template > /etc/nginx/conf.d/default.conf && nginx -g 'daemon off;'"]