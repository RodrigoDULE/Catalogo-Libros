/// <reference types="vitest/config" />
import react from '@vitejs/plugin-react'
import path from 'node:path';
import { storybookTest } from '@storybook/addon-vitest/vitest-plugin';
import { playwright } from '@vitest/browser-playwright';
import { defineConfig, loadEnv } from 'vite'

// https://vite.dev/config/
export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), '')
  const backendUrl =
    env.BACKEND_PROXY_DESARROLLO || 'http://localhost:8080'

  return {
    plugins: [react()],
    server: {
      allowedHosts: [
        'tactics-dwarf-mutiny.ngrok-free.dev'
      ],
      //nos ayuda como intermediario, si recibe una peticion cuya ruta empeiza con /libros, la reenvia al backend
      proxy: {
        '/libros': { target: backendUrl, changeOrigin: true },
        '/usuario': { target: backendUrl, changeOrigin: true },
        '/agregarfavorito': { target: backendUrl, changeOrigin: true },
        '/carritoCompra': { target: backendUrl, changeOrigin: true },
      },
    },
    test: {
      projects: [
        {
          extends: true,
          plugins: [
            storybookTest({ configDir: path.join(import.meta.dirname, '.storybook') }),
          ],
          test: {
            name: 'storybook',
            browser: {
              enabled: true,
              headless: true,
              provider: playwright({}),
              instances: [{ browser: 'chromium' }],
            },
          },
        },
      ],
    },
  }
})
