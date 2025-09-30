import { APP_BASE_HREF } from '@angular/common';
import { CommonEngine } from '@angular/ssr';
import express from 'express';
import { fileURLToPath } from 'node:url';
import { dirname, join, resolve } from 'node:path';
import bootstrap from './src/main.server';


// Function to create the Express app
export function app(): express.Express {
  const server = express();

  // Define paths for server and browser builds
  const __dirname = dirname(fileURLToPath(import.meta.url));
  const serverDistFolder = resolve(__dirname, '../dist/frontend/server');
  const browserDistFolder = resolve(__dirname, '../dist/frontend/browser');
  const indexHtml = join(serverDistFolder, 'index.html'); // index.html generado por Angular Universal

  const commonEngine = new CommonEngine();

  // Set the view engine to HTML and the views folder
  server.set('view engine', 'html');
  server.set('views', browserDistFolder);

  // Serve static files from browser build
  server.get('*.*', express.static(browserDistFolder, {
    maxAge: '1y'
  }));

  // All regular routes handled by Angular Universal
  server.get('*', (req, res, next) => {
    const { protocol, headers, baseUrl, originalUrl } = req;

    commonEngine
      .render({
        bootstrap, // Importado de main.server.ts
        documentFilePath: indexHtml,
        url: `${protocol}://${headers.host}${originalUrl}`,
        publicPath: browserDistFolder,
        providers: [
          { provide: APP_BASE_HREF, useValue: baseUrl }
        ],
      })
      .then(html => res.send(html))
      .catch(err => next(err));
  });

  return server;
}

// Start the server
function run(): void {
  const port = process.env["PORT"] || 4000;
  const server = app();

  server.listen(port, () => {
    console.log(`Node Express server listening on http://localhost:${port}`);
  });
}

// Only run the server if this file is executed directly
if (require.main === module) {
  run();
}
