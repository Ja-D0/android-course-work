# Счётчик

Лабораторная №2, [лекция 1, вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-01.md).
«Увеличить» прибавляет единицу, «Уменьшить» вычитает её до нуля.
Большим считается значение от 10, как в примере counter-app.

Java 17, XML, minSdk 23, compileSdk и targetSdk 35, AGP 8.7.3, Wrapper 8.9.
Откройте корень рабочей копии в Android Studio, синхронизируйте Gradle и запустите
counter на API 23+. Для командной строки задайте JAVA_HOME (проверено на JDK 21.0.7),
ANDROID_HOME и добавьте platform-tools в PATH. Из корня с одним запущенным устройством выполните

```sh
./gradlew :counter:assembleDebug :counter:lintDebug :counter:testDebugUnitTest
./gradlew :counter:installDebug
adb shell am start -W -n ru.coursework.counter/.MainActivity
```

На AVD API 26 проверены старт, уменьшение на нуле, граница 9/10, поворот и обратный переход к 9.
[Порядок демонстрации](COMPLETED_WORK.md) · [Перед сдачей](NEED_CHEEK.md) · [Защита](INFO_FOR_EXAM.md)
