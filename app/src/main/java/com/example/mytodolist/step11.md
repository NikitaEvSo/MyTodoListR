### Используем LazyColumn, второй шаг

Теперь заменим в OutputList компонент Column на LazyColumn.

Приятная новость, он умеет скроллится и анимированно заменять удалять элементы!

```kotlin

@Composable
fun OutputList(list: MutableList<Item>) {
    // todo Замени Column на LazyColumn
//    val scrollState = rememberScrollState()
//    Column(Modifier.horizontalScroll(state = scrollState)) {
//        for (item in list) {
////            Text(string)
//            ToDoItem(item)
//        }
//    }

    // Новая функция для показа списка
    LazyColumn() {
        items(
            items = list,
            key = { it.id }
        ) { item ->
            ToDoItem(
                item = item,
            )
        }
    }
}

```



