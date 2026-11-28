# Часть 4.1

Наследование и абстрактные классы на примере фигур, телефона, матрицы, библиотеки, сотрудников, учащихся, мебели и транспорта.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out pr01.figures.basic.BasicShapes
java -cp out pr01.inheritance.Phone
java -cp out pr01.inheritance.Person
java -cp out pr01.inheritance.Matrix
java -cp out pr01.inheritance.Reader
java -cp out pr01.inheritance.Employer
java -cp out pr01.inheritance.Learner
java -cp out pr01.inheritance.FurnitureShop
java -cp out pr01.inheritance.Transport
```
