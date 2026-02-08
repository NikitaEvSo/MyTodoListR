### Добавим MainScreen()


Удалим то, что нам больше не нужно:

```Kotlin
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyTodoListTheme {
        Greeting("Android")
    }
}
```

---

Теперь нам нужно добавить функцию MainScreen(), которая и нарисует наш экран

Замени строки:

~~~Kotlin
    Greeting(
        name = "Android",
        modifier = Modifier.padding(innerPadding)
    )
~~~

на 
```Kotlin
    MainScreen(innerPadding)
```



Добавь:
```Kotlin
// Экран
@Composable
    fun MainScreen(padding: PaddingValues) {
}
```

[Прочти про Compose](https://developer.android.com/develop/ui/compose/layouts/basics)

--- 

### Добавим @Preview функцию

Теперь сделаем так, чтобы мы могли видеть создаваемый нами элемент прямо во время написания кода.

[Прочти по @Preview](https://developer.android.com/develop/ui/compose/tooling/previews)

Добавь:

~~~Kotlin
// Это позволит нам наблюдать работу функции MainScreen без вызова эмулятора
// ссылка (прочитать, выполнить в отдельном проекте) 

@Preview(showBackground = true)
@Composable
fun PreviewsMainScreen() {
    MainScreen(PaddingValues(16.dp))
}
~~~
---

- Запусти приложение в эмуляторе, нажав на зелёный треугольник. Посмотри на работу своего преложения.


[Шаг 2](step2.md)





