# Часть 2

Статические члены класса, поиск круга с максимальной площадью и измерение времени сортировки.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out ClassesDemo circles
java -cp out ClassesDemo stopwatch
```
