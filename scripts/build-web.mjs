import { cpSync, mkdirSync, rmSync } from 'node:fs';

rmSync('www', { recursive: true, force: true });
mkdirSync('www', { recursive: true });
cpSync('src/index.html', 'www/index.html');
cpSync('node_modules/@thenick775/mgba-wasm/dist', 'www/core', { recursive: true });
console.log('web assets ready in ./www');
