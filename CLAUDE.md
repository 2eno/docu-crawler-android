# DocuCrawler für Android

Native Android-App (Kotlin, Jetpack Compose, Material 3, MVVM), die Wikis/Dokus rekursiv crawlt,
in Markdown wandelt und als ZIP oder `combined_wiki.md` für Claude exportiert – auch hinter Logins.

## Build und Test
- Tests (JVM): `./gradlew testDebugUnitTest` (CI-nah; `./gradlew test` läuft zusätzlich Release-Variante)
- Debug-APK: `./gradlew assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- JDK 17+, Android SDK 35. CI: `.github/workflows/android-debug.yml` (Debug-Build).

## Struktur (`app/src/main/java/dev/docucrawler/android/`)
- `crawler/` – Engine ohne Android-Abhängigkeit (BFS, Scope, Markdown, URL-Mapping, Cookie-Abstraktion)
- `data/` – SessionRepository, CrawlStateRepository, SettingsStore
- `service/` – Foreground-Service (`dataSync`) für den Crawl
- `export/` – ZIP/combined-Export, ProjectStorage, ShareHelper (FileProvider)
- `ui/` – MainViewModel, NavHost, Screens (Setup, Login, Dashboard, Export), Theme
- `app/src/test/` – Unit-Tests (MockWebServer, Konverter, URL, Export)

## Harte Regeln
- Login/Session ist sicherheitsrelevant: Cookies und Zugangsdaten nie loggen, nie auf Disk
  persistieren, nie in Export/Markdown/Front-Matter schreiben. HTTP-Auth-Credentials bleiben nur im
  Arbeitsspeicher und gehen ausschließlich an den passenden Host (`HttpCredentials.appliesTo`).
- `HttpCredentials.toString()` maskiert das Passwort – nicht aufweichen.
- Logout-Links, `action=edit`, `Special:` und Binärdateien dürfen nie abgerufen werden (Ausschluss-Muster).
- `crawler/` bleibt frei von Android-Imports (JVM-testbar); Android-Zugriff nur über Abstraktionen
  wie `CookieProvider`.
- Nicht ändern ohne ausdrücklichen Auftrag: Manifest-Berechtigungen, `allowBackup="false"`,
  `data_extraction_rules`, Signing/Release-Konfig in `app/build.gradle.kts`, Proguard-Regeln,
  Gradle-Wrapper/Versionen.
- Keine Keystores, Tokens oder Zugangsdaten ins Repo.
- Änderungen am Crawler/Export brauchen einen passenden Unit-Test.
- Sprache von README, Doku und Commits: Deutsch.
