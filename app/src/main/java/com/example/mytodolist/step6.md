### Выполним декомпозцию функции MainScreen

Раздели MainScreen на функцию ввода текста дела InputText и функцию вывода списка OutputList

Добавь функцию InputText.

Она должна как-то куда-то передать, по нажатию кнопки, введёное значение типа String.

Но поскольку знать "куда" и "как" - это не её дело, просто попросим её выполнить лямбду, которую
мы ей передадим. А уже в этой лямбде опишим, что, и как делать. Итак наша функция будет иметь только 
один параметр - лямбду, принимающую значение типа String. Назовём этот параметр `send`.
Вызовем лямбду по нажатию кнопки.


```kotlin
fun InputText(send: (String) -> Unit) {
    var inputText by rememberSaveable() {
        mutableStateOf("")
    }

    Row() {
        TextField(inputText, {
            inputText = it
        }, label = { Text("Введи текст здесь") })

        // Мы добавляем очистку поля ввода
        Button({
            // todo Добавь вызов лямбды send и передай в вызове значение переменной inputText
            //  send(inputText)
            inputText = ""
        }) {
            Text("ADD")
        }
    }
}


// todo Добавь и поле вывода
@Composable
fun OutputList(text: String) {
    Text(text)
}
```

В MainScreen5 остануться: 


```Kotlin
    var text by rememberSaveable() {
        mutableStateOf("Тут будет первое дело")
    }

    Column() {
        
        InputText(
            // todo Теперь опишим что нам нужно сделать при нажатии кнопки
            //  Мы хотим передать полученную строку в текстовое поле
            //   send = { string ->
            //      text = string
            //   }
            )

        OutputList(text)
    }
```

Мы выполнили операцию рефакторинга, мы разделили длинную функцию на части, каждая из которых решает
свою небольшую задачу.
