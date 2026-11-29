import { defineConfig } from 'astro/config';

export default defineConfig({
  site: 'https://unloop.nsaicharan.com',
  redirects: {
    '/testing': '/',
  },
  server: { host: true, port: 4322 },
  devToolbar: { enabled: false },
});
