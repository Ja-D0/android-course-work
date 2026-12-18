# Список студентов

Лабораторная №3, лекция 2, [вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-02.md).
Модуль `:students` использует Java 17, XML, minSdk 23, compileSdk и targetSdk 35, Gradle 8.9 и AGP 8.7.3.

Откройте корень проекта в Android Studio, укажите SDK 35 и запустите модуль students на Android API 23+. Для терминала укажите JAVA_HOME (проверено на JDK 21) и ANDROID_HOME, добавьте platform-tools в PATH. Из корня при одном подключённом устройстве выполните

```sh
./gradlew :students:assembleDebug :students:lintDebug :students:testDebugUnitTest
./gradlew :students:installDebug
adb shell am start -n ru.coursework.students/.MainActivity
```

В списке нажмите строку с именем и группой. В карточке сверьте почту и балл, нажмите «Выбрать». Имя появится над списком. Откройте другую карточку и нажмите системную кнопку «Назад». Подтверждённое имя останется прежним.

[Проверки и критерии](COMPLETED_WORK.md) · [Учебные данные](NEED_CHEEK.md) · [Защита](INFO_FOR_EXAM.md)

На эмуляторе API 26 проверены запуск, все десять строк при прокрутке, карточки первого и последнего студентов, выбор, системный возврат и сохранение данных при поворотах обоих экранов.
