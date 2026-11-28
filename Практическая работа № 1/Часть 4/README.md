# Часть 4

Перечисления для времён года, одежды, каталога магазина и марки компьютера. Для входа в учебный магазин используются demo и study123.

В ателье базовый класс называется `Clothes`, а виды одежды и интерфейсы лежат в отдельных файлах. В магазине список товаров собран в `Catalogue.java`, товар описан в `Product.java`.

Сборка и запуск из этой папки в PowerShell с JDK 17.

```powershell
chcp 65001
$OutputEncoding = [Text.Encoding]::UTF8
javac --release 17 -encoding UTF-8 -d out (Get-ChildItem -LiteralPath src/main/java -Recurse -Filter '*.java').FullName
java -cp out pr01.enums.Season
java -cp out pr01.enums.Atelier
@('demo', 'study123', '1', '1', '2', '2', '0', '-1') | java -cp out pr01.enums.OnlineStore
java -cp out pr01.enums.Computer
```
