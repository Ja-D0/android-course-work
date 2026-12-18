# Android-приложения на Java

Пять лабораторных работ и [итоговый проект «Личная библиотека»](final-project/README.md) в одном Gradle-проекте. В лабораторных работах используются Java 17 и XML-разметка. Все приложения можно установить на одно устройство.

| Визитка | Счётчик | Студенты | Заметки | Библиотека |
|:---:|:---:|:---:|:---:|:---:|
| [<img src="docs/screenshots/businesscard.png" width="160" alt="Визитка">](docs/screenshots/businesscard.png) | [<img src="docs/screenshots/counter.png" width="160" alt="Счётчик">](docs/screenshots/counter.png) | [<img src="docs/screenshots/students.png" width="160" alt="Студенты">](docs/screenshots/students.png) | [<img src="docs/screenshots/notes.png" width="160" alt="Заметки">](docs/screenshots/notes.png) | [<img src="docs/screenshots/library.png" width="160" alt="Библиотека">](docs/screenshots/library.png) |

## Лабораторные работы

Для каждой лекции из [банка заданий](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/README.md) выполнен рекомендованный вариант № 1. Нумерация лекций начинается с нуля, лабораторных — с единицы.

| № | Приложение | Что можно проверить | Модуль Gradle | Ветка |
|---|---|---|---|---|
| 1 | [Визитка разработчика](00-business-card/README.md) | Показ приветствия через Toast и компоновку экрана при повороте | `:business-card` | `lab/01` |
| 2 | [Счётчик](01-counter/README.md) | Нижнюю границу, смену статуса при переходе с 9 на 10 и сохранение значения при повороте | `:counter` | `lab/02` |
| 3 | [Список студентов](02-students/README.md) | Прокрутку RecyclerView, открытие карточки и возврат имени через Activity Result API | `:students` | `lab/03` |
| 4 | [Заметки](03-notes/README.md) | Создание, редактирование и удаление записей в Room, сохранение сортировки в SharedPreferences | `:notes` | `lab/04` |
| 5 | [Клиент библиотеки](04-library/README.md) | Поиск книг через Retrofit, загрузку карточки по идентификатору и чтение кэша Room при ошибке сети | `:library` | `lab/05` |

## Быстрый запуск в Android Studio

1. Откройте корень репозитория с файлом [settings.gradle](settings.gradle).
2. В **SDK Manager** установите Android SDK Platform 35. В настройках **Gradle JDK** выберите JDK 21.
3. Дождитесь синхронизации Gradle. Для первой загрузки зависимостей нужен интернет.
4. Запустите эмулятор или подключите устройство с Android 6.0 (API 23) или новее.
5. Выберите модуль из таблицы, например `counter`, и нажмите **Run**.

Для каталога книг используется [Gutendex](https://gutendex.com/). Ключ API не требуется. Чтобы проверить работу без сети, сначала дождитесь непустой выдачи, затем отключите интернет и повторите поиск. Приложение покажет последний сохранённый список с предупреждением.

## Сборка из терминала

Команды выполняются из корня проекта. Укажите путь к JDK 21 в `JAVA_HOME`, а путь к Android SDK — в `ANDROID_HOME` или в свойстве `sdk.dir` файла `local.properties`. В Windows PowerShell используйте `.\gradlew.bat` вместо `./gradlew`.

Собрать отладочные APK всех приложений и запустить Android Lint можно одной командой.

```sh
./gradlew assembleDebug lintDebug
```

Чтобы собрать только счётчик, укажите имя модуля перед задачей Gradle.

```sh
./gradlew :counter:assembleDebug
```

APK каждого приложения находится в каталоге `app/build/outputs/apk/debug/` соответствующей работы. Для счётчика это `01-counter/app/build/outputs/apk/debug/counter-debug.apk`.

Для установки и запуска подключите одно устройство и добавьте каталог `platform-tools` из Android SDK в `PATH`.

```sh
adb devices
./gradlew :counter:installDebug
adb shell am start -W -n ru.coursework.counter/.MainActivity
```

Команды запуска остальных приложений приведены в их README по ссылкам в таблице.

## Конфигурация проекта

| Параметр | Значение |
|---|---|
| Уровень языка Java | 17 |
| Проверенная версия JDK для сборки | 21 |
| Android SDK | minSdk 23, compileSdk 35, targetSdk 35 |
| [Android Gradle Plugin](build.gradle) | 8.7.3 |
| [Gradle Wrapper](gradle/wrapper/gradle-wrapper.properties) | 8.9 |

## Проверка и подготовка к защите

В отчётах собраны критерии приёмки и сценарии ручной проверки. Перед сдачей сверьте учебные данные, а для защиты разберите ключевые методы и вопросы по коду.

| Работа | Реализация и проверки | Перед сдачей | Подготовка к защите |
|---|---|---|---|
| Визитка | [Отчёт](00-business-card/COMPLETED_WORK.md) | [Проверить данные](00-business-card/NEED_CHEEK.md) | [Разбор кода](00-business-card/INFO_FOR_EXAM.md) |
| Счётчик | [Отчёт](01-counter/COMPLETED_WORK.md) | [Проверить данные](01-counter/NEED_CHEEK.md) | [Разбор кода](01-counter/INFO_FOR_EXAM.md) |
| Студенты | [Отчёт](02-students/COMPLETED_WORK.md) | [Проверить данные](02-students/NEED_CHEEK.md) | [Разбор кода](02-students/INFO_FOR_EXAM.md) |
| Заметки | [Отчёт](03-notes/COMPLETED_WORK.md) | [Проверить данные](03-notes/NEED_CHEEK.md) | [Разбор кода](03-notes/INFO_FOR_EXAM.md) |
| Библиотека | [Отчёт](04-library/COMPLETED_WORK.md) | [Проверить данные](04-library/NEED_CHEEK.md) | [Разбор кода](04-library/INFO_FOR_EXAM.md) |

В модулях нет исходников автоматических тестов. Задача `testDebugUnitTest` возвращает `NO-SOURCE`. Для проверки поведения используйте сценарии из `COMPLETED_WORK.md` на эмуляторе или устройстве.

## Итоговый проект

[Личная библиотека](final-project/README.md) — самостоятельное приложение `:personal-library`. Каталог загружается из Gutendex. Избранные книги и последняя успешная выдача доступны без сети. Имя читателя сохраняется между запусками.

| Каталог | Карточка книги | Избранное |
|:---:|:---:|:---:|
| [<img src="docs/screenshots/personal-catalog.png" width="160" alt="Каталог">](docs/screenshots/personal-catalog.png) | [<img src="docs/screenshots/personal-detail.png" width="160" alt="Карточка книги">](docs/screenshots/personal-detail.png) | [<img src="docs/screenshots/personal-favorites.png" width="160" alt="Избранное">](docs/screenshots/personal-favorites.png) |

[Задание](https://github.com/akozadaev/java_course/blob/main/Java_mobile/presentations/final-assessment.md) · [Реализация и проверки](final-project/COMPLETED_WORK.md) · [Перед сдачей](final-project/NEED_CHEEK.md) · [Подготовка к защите](final-project/INFO_FOR_EXAM.md)
