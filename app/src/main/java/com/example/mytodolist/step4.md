

### Добавим текстовое поле
 
И сделаем так, чтобы текст из поля ввода переносился в текстовое поле при нажатии кнопки.

Организуем элементы в колонку, используя Column

Теперь у нас есть список! Правда пока только из одного элемента.

Измени код:
```Kotlin
@Composable
fun MainScreen(padding: PaddingValues) {

    var inputText by remember() {
        mutableStateOf("")
    }

    // todo Добавь состояние для хранения значения текста в текстовом поле
//      var text by remember() {
//        mutableStateOf("Тут будет первое дело")
//      }
    
    
    // Поместим компоненты в колонку
    Column() {
        
        // Помещаем здесь наш ряд ввода текста с кнопкой
        
        Row() {
            TextField(inpText, {
                inputText = it
            }, label = { Text("Введи текст здесь") })
            
            Button({
                inputText = ""
                // todo Теперь кнопка должна передать значение inputText
                //  в text. Добавь строку 
                //  text = inputText
            }) {
                // todo Добавь надпись на кнопке
                //  Text("ADD")
            }
        }
        
        // todo Добавь разделитель, для красоты
        //  Spacer(Modifier.height(32.dp))
        
        // todo Добавь текстовое поле Text, отображающей значение состояния  text
        //  Text(text)
    }
}
```



