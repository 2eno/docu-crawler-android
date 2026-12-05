---
paths:
  - "app/src/main/java/dev/docucrawler/android/crawler/**/*.kt"
  - "app/src/main/java/dev/docucrawler/android/data/SessionRepository.kt"
---
# Crawler und Session
- Cookie-Header wird per OkHttp-Network-Interceptor bei jedem Request/Redirect-Hop live gesetzt;
  `Set-Cookie`-Antworten werden zurückgeschrieben. Dieses Verhalten erhalten.
- Basic-Auth nur an denselben Host senden, nie in Logs oder Dateien ausgeben.
- Scope: gleicher Host, standardmäßig unterhalb des Pfad-Präfixes der Start-URL.
- Dateiablage exakt nach URL-Pfad (`/docs/guide/` → `docs/guide/index.md`), YAML-Front-Matter
  (`title`, `source`, `crawled_at`) beibehalten.
- Bilder: jede URL nur einmal, nur `image/*`, Größenlimit beachten, Fallback auf Vorschaubild.
