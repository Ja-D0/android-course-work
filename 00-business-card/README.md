# Визитка разработчика

Лабораторная №1, [лекция 0, вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-00.md).
Цель работы — пройти путь от XML-разметки до установки приложения и обработки первого нажатия.

## Среда и запуск

Установленная Android Studio 2026.2. Командная сборка проверена на Microsoft OpenJDK 21.0.7,
уровень исходников и байткода Java 17. Gradle Wrapper 8.9, Android Gradle Plugin 8.7.3,
minSdk 23, compileSdk и targetSdk 35.

Откройте корень рабочей копии в Studio, установите Android SDK Platform 35 через SDK Manager,
дождитесь Gradle Sync и выберите модуль business-card. Запустите виртуальное устройство API 23+
в Device Manager и нажмите Run. Для запуска из терминала нужны JAVA_HOME, ANDROID_HOME
и platform-tools в PATH. Из корня при одном подключённом устройстве выполните

```sh
./gradlew :business-card:assembleDebug :business-card:lintDebug :business-card:testDebugUnitTest
./gradlew :business-card:installDebug
adb shell am start -W -n ru.coursework.businesscard/.MainActivity
```

## Что происходит при запуске

Android находит стартовую Activity по MAIN и LAUNCHER в манифесте.
Метод onCreate загружает activity_main.xml и назначает обработчик кнопке.
В верхней части экрана видны инициалы, ФИО и группа. Ниже идут три профессиональных
интереса и кнопка «Показать приветствие». Если высоты не хватает, прокрутите страницу.
Нажатие вызывает короткий Toast «Привет от разработчика!». Он исчезает сам,
экран остаётся открытым. Данные для замены перечислены в [NEED_CHEEK.md](NEED_CHEEK.md).

На эмуляторе Pixel 7 Pro API 33 проверены установка, холодный старт, содержимое экрана
и текст Toast после нажатия. Сборка и Lint прошли, подробности в [отчёте](COMPLETED_WORK.md).
Для подготовки к защите см. [разбор кода](INFO_FOR_EXAM.md).

На дополнительном AVD API 26 после поворота в альбомную ориентацию проверены прокрутка до кнопки, нажатие и выход на домашний экран через «Назад».
