### Выведем список на экран

Теперь покажем список на экране

Для этого:
1) Нам нужно сохранять не текст, а список,
Замените:
```kotlin
    var text by rememberSaveable() {
    mutableStateOf("Тут будет первое дело")
}
```

на 

```kotlin
val list = remember { mutableStateListOf<String>() }
```

2) Нам нужно помещать полученную строку не в переменную text, а добавлять к списку

Замените:

```kotlin
     InputText(
            // todo Теперь опишим что нам нужно сделать при нажатии кнопки
            //  Мы хотим передать полученную строку в текстовое поле
            //   send = { string ->
            //      text = string
            //   }
            )
```

на:

```kotlin
    InputText(
            send = { string ->
                list.add(string)
            }
        )
```

3) Теперь нам нужно передавать в функцию OutputList не текст, а список

Замените:

```kotlin
    OutputList(text)
```
на

```kotlin
    OutputList(list)
```

И, конечно, измените логику работы OutputList, покажем первый элемент списка.

```kotlin
@Composable
fun OutputList(list: MutableList<String>) {
    if (list.isNotEmpty()) {
        Text(list.last())
    }
}
```

Или даже весь список в цикле.
```kotlin
@Composable
fun OutputList(list: MutableList<String>) {
    Column(){
        for (string in list) {
            Text(string)
        }
    }
}
```