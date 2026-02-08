### Добавим удаление заданий из списка

Пока при нажатии на кнопку Del, у нас ничего не происходит.
Исправим это.


```kotlin
// todo Добавь лямду, которая будет вызываться при нажатии кнопки Del
@Composable
fun ToDoItem(item:Item, delete: () -> Unit){
    Row(){
        Text(item.text, fontSize = 62.sp)
        Button({delete()}) {Text("Del") }
    }
}

// todo Передай функцию удаления элемента списка при вызове ToDoItem()
LazyColumn() {
    items(
        items = list,
        key = { it.id }
    ) { item ->
        ToDoItem(
            item = item,
            delete = {
                list.remove(item)
            }
        )
    }
}
```



