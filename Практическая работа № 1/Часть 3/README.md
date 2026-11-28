# Часть 3

Абстрактные геометрические фигуры и перемещение объектов через интерфейс Movable.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out pr01.figures.TestShapes
java -cp out pr01.movement.TestMovable
```
