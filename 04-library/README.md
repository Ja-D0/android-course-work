# Клиент библиотеки · Лабораторная №5, лекция 4

[Вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-04.md). Приложение загружает первую страницу [Gutendex](https://gutendex.com/), ищет книги, открывает карточки по идентификатору и сохраняет последний успешный список в Room. Ключ не нужен.

## Запуск

Откройте корень проекта в Android Studio. Выберите Gradle JDK 21, установите Android SDK 35 и запустите модуль `library` на устройстве с API 23 или выше. Код использует Java 17 и XML, minSdk 23, compileSdk и targetSdk 35, AGP 8.7.3, Gradle 8.9. Для командной строки задайте JAVA_HOME и ANDROID_HOME, добавьте platform-tools в PATH. При одном подключённом устройстве из корня выполните

```sh
./gradlew :library:assembleDebug :library:lintDebug :library:testDebugUnitTest
adb install -r 04-library/app/build/outputs/apk/debug/library-debug.apk
adb shell am start -W -n ru.coursework.library/.MainActivity
```

## Демонстрация

Откройте каталог, найдите Frankenstein и нажмите на строку. Сверьте название с карточкой. Вернитесь назад, отключите сеть и повторите поиск. Сохранённые результаты должны сопровождаться предупреждением. Верните соединение, проверьте отдельно пробелы и заведомо отсутствующее название.

Подробные [критерии и результаты](COMPLETED_WORK.md), [проверка перед сдачей](NEED_CHEEK.md), [вопросы защиты](INFO_FOR_EXAM.md).

На эмуляторе API 26 проверены каталог, поиск, карточка, поворот обоих экранов, Back, пустой ввод и показ кэша при сетевом сбое. На API 34 проверен запуск без сохранённых данных при недоступном каталоге. Успешный пустой ответ проверен отдельно на временной копии с локальным сервером.
