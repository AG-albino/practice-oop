# Часть 1

Массивы, циклы, аргументы командной строки и методы.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out pr01.intro.SumAndAverage
'5 -3 8 0 12 -1' | java -cp out pr01.intro.InputArray
java -cp out pr01.intro.CommandLineArguments alpha "two words" 42
java -cp out pr01.intro.HarmonicSeries
java -cp out pr01.intro.Factorial 6
```
