# Favorite Places

Учебное задание №13. Android-приложение на Kotlin: список интересных мест.

## Функциональность
- RecyclerView с двумя типами CardView и двумя ViewHolder.
- ViewBinding, Fragment, FloatingActionButton.
- Добавление карточек с выбором типа, переключение избранного.
- Восстановление списка при пересоздании экрана; постоянного хранилища нет.

## Запуск
Откройте корневую папку проекта в Android Studio. Требуются JDK 17, Android SDK 35 и Gradle 8.9. Выполните Gradle Sync и запустите app на устройстве или эмуляторе API 24+.

## Предварительный вид
![Сгенерированный макет](preview.png)

Изображение — сгенерированный макет, не подтверждение запуска. После запуска сделайте настоящий скриншот и добавьте его в репозиторий. Сборка и запуск в среде создания архива не проверялись.

Gradle Wrapper не включён: в Android Studio выберите локальный Gradle 8.9 в Settings → Build, Execution, Deployment → Build Tools → Gradle, либо установите Gradle 8.9 и выполните `gradle wrapper --gradle-version 8.9`.
