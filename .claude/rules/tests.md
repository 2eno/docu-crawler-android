---
paths:
  - "app/src/test/**/*.kt"
---
# Tests
- JVM-Unit-Tests ohne Emulator; HTTP über MockWebServer, keine echten Netzwerkaufrufe.
- Ausführen: `./gradlew testDebugUnitTest`.
- Tests liegen spiegelbildlich zu `crawler/` und `export/`.
