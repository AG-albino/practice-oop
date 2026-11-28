# Дата и время

Задания 1–4 части 3. Дата сдачи в первом задании выводится как время запуска программы.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out pr02.AssignmentTime "01.11.2026 10:00"
'01.01.2000 08:30' | java -cp out pr02.CompareDates
java -cp out pr02.StudentBirthDate
'2024 2 29 16 45' | java -cp out pr02.CalendarDate
```
