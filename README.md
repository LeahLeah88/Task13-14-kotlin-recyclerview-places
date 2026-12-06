# Favorite Places

Android-приложение для управления списком интересных
мест, разработанное на языке Kotlin.

Учебные задания №13 и №14.

## Задание №13

Реализация RecyclerView с несколькими типами
элементов списка.

### Функциональность

- Использование ViewBinding.
- Реализация экрана на Fragment.
- Отображение списка через RecyclerView.
- Использование CardView.
- Два типа элементов списка.
- Добавление элементов через FloatingActionButton.
- Добавление и удаление отметки избранного.

## Задание №14

Расширение функциональности RecyclerView
и реализация дополнительных операций со списком.

### Функциональность

- Добавление новых элементов через FAB.
- Удаление элементов свайпом (Swipe-to-Delete).
- Перемещение элементов (Drag-and-Drop).
- Редактирование названия элемента.
- Отмена удаления через Snackbar.
- Динамическое обновление списка.

## Используемые технологии

- Kotlin
- Android SDK
- Android Studio
- ViewBinding
- Fragment
- RecyclerView
- CardView
- FloatingActionButton
- ItemTouchHelper
- AlertDialog
- Snackbar
- Material Design
- XML Layouts

## Структура проекта

- MainActivity — основная Activity.
- PlacesFragment — экран управления списком.
- Place — модель данных.
- PlacesAdapter — адаптер RecyclerView.
- NormalViewHolder — обычная карточка.
- FeaturedViewHolder — большая карточка.

## Особенности реализации

Для отображения разных типов элементов
используется метод getItemViewType().

Для перемещения и удаления элементов
используется ItemTouchHelper.

Для оптимизированного обновления списка
используются методы:

- notifyItemInserted()
- notifyItemRemoved()
- notifyItemMoved()
- notifyItemChanged()

## Запуск приложения

1. Клонировать репозиторий.
2. Открыть проект в Android Studio.
3. Настроить JDK 17, Android SDK 35 и Gradle 8.9.
4. Выполнить Gradle Sync.
5. Запустить приложение на эмуляторе
   или физическом Android-устройстве.

## Предварительный вид приложения

<img width="551" height="968" alt="image" src="https://github.com/user-attachments/assets/9d84cc09-6a07-4153-9cbb-1de9472f9e84" />


Сгенерированный макет интерфейса задания №13.

## Назначение проекта

Проект выполнен в рамках учебных заданий
№13 и №14 по Android-разработке на Kotlin.
