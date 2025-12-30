import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';
var global = window;
bootstrapApplication(App, appConfig)
  .catch((err) => console.error(err));
