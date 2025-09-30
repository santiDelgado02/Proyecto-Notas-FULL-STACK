import { bootstrapApplication } from '@angular/platform-browser';
import { AppComponent } from './app/app.component';
import { config } from './app/app.config.server';

// Exporta una función async nombrada
export async function bootstrapServer() {
  return bootstrapApplication(AppComponent, config);
}

export default bootstrapServer;