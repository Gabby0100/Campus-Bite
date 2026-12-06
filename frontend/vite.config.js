import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// Dev: React on :5173 proxies /api to Spring Boot on :8080.
export default defineConfig({
  plugins: [react()],
  server: { proxy: { "/api": "http://localhost:8080" } },
});
