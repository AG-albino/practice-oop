# Исключения

Деление на ноль, блоки catch и finally, проброс исключения и повтор ввода. В режимах 1-int, 2-raw, 5-raw и 6-raw исключение ожидается.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out ExceptionDemo 1-int
java -cp out ExceptionDemo 1-double
java -cp out ExceptionDemo 1-catch
'Qwerty' | java -cp out ExceptionDemo 2-raw
'0' | java -cp out ExceptionDemo 2
'1.2' | java -cp out ExceptionDemo 3
'1' | java -cp out ExceptionDemo 4
java -cp out ExceptionDemo 5-raw
java -cp out ExceptionDemo 5
java -cp out ExceptionDemo 6-raw
java -cp out ExceptionDemo 6
'' | java -cp out ExceptionDemo 7-throws
'' | java -cp out ExceptionDemo 7-catch
@('', 'MIREA') | java -cp out ExceptionDemo 8
```
