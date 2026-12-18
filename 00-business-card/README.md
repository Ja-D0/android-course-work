# Визитка разработчика

Лекция 0, [вариант 1](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/lecture-00.md). На экране показаны ФИО, группа и
три профессиональных интереса. Кнопка «Показать приветствие» выводит короткое
сообщение (Toast).

В визитке используются учебные данные. ФИО, инициалы, группу и интересы можно
заменить в [strings.xml](app/src/main/res/values/strings.xml).

Приложение использует Java 17, XML, Android SDK 35 (`compileSdk` и `targetSdk` 35,
`minSdk` 23), Android Gradle Plugin 8.7.3 и Gradle Wrapper 8.9.

Откройте корень репозитория в Android Studio, дождитесь синхронизации Gradle
и запустите модуль `business-card` на эмуляторе или устройстве с Android API 23+.
Из корня репозитория можно собрать APK и запустить Android Lint:

```sh
./gradlew :business-card:assembleDebug :business-card:lintDebug
```

Для ручной проверки откройте приложение, проверьте ФИО, группу и три интереса,
затем нажмите «Показать приветствие». Должно появиться сообщение «Привет! Рад знакомству.».

Сборка APK и Android Lint прошли из корня репозитория на временной копии проекта.
Запуск на устройстве или эмуляторе предстоит проверить.
