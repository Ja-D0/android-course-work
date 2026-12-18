# Учебные работы по Android

Откройте корень `android-course-work` в Android Studio и дождитесь синхронизации Gradle.
Каждое реализованное приложение подключается как отдельный Android-модуль в
[settings.gradle](settings.gradle). Визитка доступна как модуль `:business-card`.

Из корня репозитория можно собрать все подключённые приложения командой
`./gradlew assembleDebug`. В таблице — рекомендуемые варианты заданий.

| Тема | Работа | Состояние |
|---|---|---|
| 0. Первый экран | [Визитка разработчика](00-business-card/README.md) | Реализована |
| 1. События и состояние | [Счётчик](01-counter/README.md) | Запланирован |
| 2. Списки и навигация | [Список студентов](02-students/README.md) | Запланирован |
| 3. Локальные данные | [Заметки](03-notes/README.md) | Запланированы |
| 4. Сеть | [Клиент библиотеки](04-library/README.md) | Запланирован |

Итоговую «Личную библиотеку» можно развивать в каталоге `04-library`. Для сдачи
можно отмечать коммиты тегами `hw-00`–`hw-04` и `final`.

[Банк заданий](https://github.com/akozadaev/java_course/blob/main/Java_mobile/assignments/README.md) · [Требования к итоговому проекту](https://github.com/akozadaev/java_course/blob/main/Java_mobile/presentations/final-assessment.md)
