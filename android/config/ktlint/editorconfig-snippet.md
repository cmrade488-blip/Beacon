# ktlint uses the repository root `.editorconfig`.

No extra ktlint config file is required. Rules of interest:
- `indent_size = 4` (Kotlin)
- `max_line_length` controlled via detekt for analysis; ktlint follows `.editorconfig`

Run:
```bash
./gradlew ktlintCheck
./gradlew ktlintFormat
```
