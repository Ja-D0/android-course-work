# Заметки · лабораторная №4

[Лекция 3, вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-03.md). Java 17 и XML, minSdk 23, compileSdk и targetSdk 35. Нужны Android SDK 35, JDK 17 или 21 и устройство с API 23+. Задайте ANDROID_HOME или sdk.dir в local.properties. При первом запуске Gradle потребуется доступ к репозиториям зависимостей.

Откройте корень проекта в Android Studio и выберите модуль `:notes`. Из корня рабочей копии с adb в PATH и одним подключённым устройством выполните

```sh
./gradlew :notes:assembleDebug :notes:lintDebug :notes:testDebugUnitTest
./gradlew :notes:installDebug
adb shell am start -n ru.coursework.notes/.MainActivity
```

Создайте две заметки через «Добавить заметку». Заголовок обязателен. Нажмите строку, чтобы изменить или удалить запись. Снимите флажок «Сначала новые» и перезапустите приложение. Должны сохраниться обе записи и порядок от старой к новой.

[Ход работы и проверки](COMPLETED_WORK.md) · [Подготовка к защите](INFO_FOR_EXAM.md) · [Перед сдачей](NEED_CHEEK.md)

На эмуляторе API 26 проверены запуск, пустой заголовок, создание, просмотр, изменение с поворотом, отмена, удаление и сохранность порядка и записей после остановки процесса. Кнопка «Отмена» и дата создания отображаются на русском языке независимо от языка устройства.
