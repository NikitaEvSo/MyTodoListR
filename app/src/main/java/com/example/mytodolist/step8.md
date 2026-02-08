### Добавим скроллинг к списку

Если список будет иметь много элементов, потребуется скроллинг, давайте его добавим.
Нам потребуемся сохранять положение скроллинга, для этого будем использовать переменную 
val scrollState = rememberScrollState()

После добавления скроллинга к Column, функция станет такой :

```kotlin
@Composable
fun OutputList(list: MutableList<String>) {
    val scrollState = rememberScrollState()
    
    Column(Modifier.horizontalScroll(state = scrollState)) {
        
        for (string in list) {
            Text(string)
        }
        
    }
}
```

