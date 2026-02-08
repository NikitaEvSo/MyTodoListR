
Теперь добавим кнопку, мы поместим её в одном ряду с полем ввода, для этого используем контейнер Row - Ряд 


Измени код:
```Kotlin
@Composable
fun MainScreen(padding: PaddingValues ) {

    var inputText by remember() {
        mutableStateOf("")
    }

    Row() {
        TextField(
            inputText,
            {
                inputText = it
            },
            label = { Text("Введи текст здесь") }
        )

        
        Button({
            // Действие по нажатию кнопки
            // todo Добавь очистку поля ввода
            //  inputText = ""
        }) {
            // То, что будет показано в ряд внутри кнопки
            // todo Добавь надпись на кнопке
            //  Text("ADD")
        }
    }
}
```



