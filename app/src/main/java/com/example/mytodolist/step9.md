### Добавим кнопку удаления задачи

Теперь один элемент списка должен быть не просто строкой, а составным элементом.

```kotlin
@Composable
fun ToDoItem(string:String){
    Row(){
        Text(string)
        Button({}) {Text("Del") }
    }
}
```

И мы будем его использовать так:

```kotlin
@Composable
fun OutputList(list: MutableList<String>) {
    val scrollState = rememberScrollState()
    Column(Modifier.horizontalScroll(state = scrollState)) {
        for (string in list) {
//            Text(string)
            ToDoItem(string)
        }
    }
}
```
