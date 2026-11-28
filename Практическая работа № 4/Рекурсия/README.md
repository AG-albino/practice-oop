# Рекурсия

Задачи 4–8 для четвёртого номера в журнале. В задаче 7 логарифмическая глубина рекурсивного поиска делителя не означает логарифмическое время. В худшем случае выполняется до O(√n) проверок.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
'3 6' | java -cp out RecursionDemo 4
'70908' | java -cp out RecursionDemo 5
'97' | java -cp out RecursionDemo 6
'360' | java -cp out RecursionDemo 7
'level' | java -cp out RecursionDemo 8
```
