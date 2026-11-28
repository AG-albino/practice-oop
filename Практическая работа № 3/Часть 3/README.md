# Часть 3

Примеры обработки событий Swing. Калькуляторы, выбор страны и текстовый редактор.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out EventsDemo calculator
java -cp out EventsDemo countries
java -cp out EventsDemo editor
java -cp out EventsDemo keypad
```
