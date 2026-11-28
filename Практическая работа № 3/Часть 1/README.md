# Часть 1

Окна Swing с футбольным табло, случайными фигурами, изображением и анимацией.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out GraphicsDemo football
java -cp out GraphicsDemo shapes
java -cp out GraphicsDemo image assets/demo.png
java -cp out GraphicsDemo animation
```
