### Добавляем поле ввода и кнопку

>Сейчас мы добавим в проект поле ввода, которое позволит нам ввести строку и как-то её использовать.


Но чтобы мы могли ввести строку по буквам, её требуется где-то хранить?
Для этого мы используем переменную inputText



Замени MainScreen:

```Kotlin
/*
Поле текстового ввода.
*/
@Composable
fun MainScreen(padding: PaddingValues) {

    // remember - чтобы запомнить значение переменной между обновлениями композиции
    // mutableStateOf - переменная хранит состояние, ведь нам нужно, чтобы композиция перерисовалась, 
    // если значение inputText измениться
    
    var inputText by remember() {
        mutableStateOf("")
    }

    TextField(
        inputText,
     
        { textInField->
            inputText = textInField
        },
        label = { Text("Введи текст здесь") }
    )
}
```

[Прочти по состояния](https://developer.android.com/develop/ui/compose/state)
