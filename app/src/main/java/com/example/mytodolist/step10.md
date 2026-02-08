### Используем LazyColumn, первый шаг

Используем LazyColumn. 

Но перед этим сделаем ещё кое-что. Чтобы правильно удалять выполненные задания, нужно, чтобы каждый элемент списка был уникальным.

А String - строки названий наших задач, могут повторяться. 

Воспользуемся таким приёмом, - поместим строку в класс, каждый объект которого будет уникальным.
Такой класс будет, по сути классом - оболочкой, он как фантик конфету, обернёт нашу строку.

Класс будет такой:

```kotlin
data class Item(val text: String)
```

Но пока уникальности мы не достигли. И, чтобы каждый объект класса был уникальным, добавим поле, имеющее значение, которое никогда не повториться. 
Используем класс UUID, который обеспечить уникальность значения.

```kotlin
data class Item(val text: String, val id: String = UUID.randomUUID().toString())
```

Здесь параметр id имеет значение по умолчанию, которое генерируется всякий раз при создании объекта.

Теперь необходимо привести в соответствие остальной код

```kotlin

data class Item(val text: String, val id: String = UUID.randomUUID().toString())

// todo Замени String на Item
@Composable
//fun OutputList(list: MutableList<String>) {
fun OutputList(list: MutableList<Item>) {
    val scrollState = rememberScrollState()
    Column(Modifier.horizontalScroll(state = scrollState)) {
        // todo Замени имя переменной на item, для понятности
        for (item in list) {
            ToDoItem(item)
        }
    }
}

@Composable
fun MainScreen(padding: PaddingValues) {
    // todo Замени String на Item
    // val list = remember { mutableStateListOf<String>() }
    val list = remember { mutableStateListOf<Item>() }

    Column() {
        InputText(
            send = { string ->
                // todo Замени String на Item
                // list.add(string)
                // Обернём строку в Item
                list.add(Item(text = string))
            }
        )
        OutputList(list)
    }
}

// todo Замени String на Item
@Composable
//fun ToDoItem(string:String){
fun ToDoItem(item: Item) {
    Row() {
        // Text(string)
        Text(item.text)
        Button({}) { Text("Del") }
    }
}
```



