# Личная библиотека

Итоговый проект курса «Разработка мобильных приложений на Java». Приложение показывает русскоязычную выдачу [Gutendex](https://gutendex.com/books/?languages=ru), сохраняет последнюю загрузку и позволяет собрать собственное избранное. Ключ API не нужен.

## Запуск

Откройте корень репозитория в Android Studio. Выберите JDK 21 для Gradle, установите Android SDK Platform 35, дождитесь синхронизации и запустите `personal-library` на устройстве с Android 6.0 или новее. Используются Java 17, minSdk 23, compileSdk и targetSdk 35, AGP 8.7.3, Gradle 8.9.

Для запуска из терминала задайте `JAVA_HOME` и `ANDROID_HOME`, добавьте `platform-tools` в `PATH`. Выполните в корне с одним подключённым устройством.

```sh
./gradlew :personal-library:assembleDebug :personal-library:lintDebug :personal-library:testDebugUnitTest
adb install -r final-project/app/build/outputs/apk/debug/personal-library-debug.apk
adb shell am start -W -n ru.coursework.personal/.MainActivity
```

При первом запуске с интернетом появятся книги. Откройте любую, нажмите «В избранное» и вернитесь к списку. Во вкладке «Избранное» должна остаться выбранная книга. Для проверки кэша отключите сеть, принудительно остановите приложение и запустите повторно.

На эмуляторе Android 14 проверены загрузка и повтор запроса, навигация, поворот, добавление и удаление, имя и перезапуск без сети. Встроенных тестов нет. Подробности и ограничения собраны в [отчёте](COMPLETED_WORK.md).

[Перед сдачей](NEED_CHEEK.md) · [Разбор реализации и сценарий защиты](INFO_FOR_EXAM.md)
