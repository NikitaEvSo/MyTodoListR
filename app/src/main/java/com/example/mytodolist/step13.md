### Как сохранить данные в памяти

Для этого используем механизм [SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)

Добавьте этот код в конце файла MainActivity.kt

```kotlin
// todo Создай объект который будет сохранять и восстанавливать данные


// потребуется импорт
// import android.content.Context


const val PREF_NAME = "lab_prefs"
const val KEY_STRING = "single_string"
const val KEY_ITEMS = "items"


object TodoStorage {
    // SharedPreferences сохраняем значения в постоянной памяти телефона, каждому значению присвоен ключ
    // Здесь это ключ single_item для строки имени. lab_prefs - это имя хранилища


    // У нашего object TodoStorage - (object - это такой класс, у которого только один объект)
    // создаём две функции:

    // Для сохраниния в памяти
    fun saveString(context: Context, text: String) {
        // получаем ссылку на хранилище
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        // Созраняем значение
        prefs.edit().putString(KEY_STRING, text).apply()
    }


    // И для чтения
    fun loadString(context: Context): String? {
        // получаем ссылку на хранилище
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        // Получаем значение
        val text = prefs.getString(KEY_STRING, null)

        // Возвращаем значение из функции
        return text
    }


    fun saveList(context: Context, list: List<Item>) {
        // получаем ссылку на хранилище
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        val sb = StringBuilder()
        // в цикле добавляем к StringBuilder все строки нашего списка дел.
        // Санитизация: убираем переносы строк из текста, чтобы не сломать формат

//    for (textItem in list) {
//        sb.append(textItem.text.replace("\n", " "))
//        sb.append("\n")
//    }

        // Напишем этот код в современном стиле
        list.forEach {
            sb.append(it.text.replace("\n", " ")).append("\n")
        }

        // Созраняем значение
        prefs.edit().putString(KEY_ITEMS, sb.toString()).apply()
    }

    // И для чтения
    fun loadList(context: Context): MutableList<Item> {
        // получаем ссылку на хранилище
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        // Получаем значение
        val raw = prefs.getString(KEY_ITEMS, "") ?: ""

        // Создаём пустой список, куда поместим резульатат
        val result = mutableListOf<Item>()

        // Если прочитанная из памяти строка не пуста, разбиваем её на строки, получаем список
        if (raw.isNotEmpty()) {
            val strings: List<String> = raw.split("\n")
            // Пробегаем по списку
            strings.forEachIndexed { index, string ->

                if (string.isNotBlank()) {
                    // Используем индекс как ID для простоты,
                    // а новые дела получат случайный уникальный индекс UUID
                    result.add(Item(id = index.toString(), text = string))
                }
            }
        }
        return result
    }
}
```

Теперь, нам нужно сохранить данные, при закрытии приложения и загрузить их при открытии.
Добавьте этот код в MainScreen

```kotlin
// Существующий код  ---------------------------------------------
@Composable
fun MainScreen(padding: PaddingValues) {

    val list = remember { mutableStateListOf<Item>() }
// ... -----------------------------------------------------------
    
    // todo Добавим код для сохранения и востановления данных (Начало)
    val context = LocalContext.current

    //region Блок сохранения данных

    // Сохранение данных - длительная операция, поэтому её необходимо выполнять,
    // не каждый раз при добавлении дела к списку, 
    // а только тогда, когда приложение будет свёрнуто и будет готово к завершению.
    // Для этого нам нужно иметь иноформацию о состоянии цикла активити. Об этом знает "владелец цикла"
    val lifecycleOwner = LocalLifecycleOwner.current
    
    // LaunchedEffect - запускает корутину, которая выполняется только один раз при первой Recomposition
    // Logic: Загрузка - получаем данные из SharedPreferences
    LaunchedEffect(Unit) {
        list.addAll(TodoStorage.loadList(context))
    }

    // Logic: Сохранение при сворачивании приложения
    DisposableEffect(lifecycleOwner) {
        // наблюдатель, который проверяет, что состояние активити стало = ON_STOP
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                // в этом случае мы сохраняем список
                TodoStorage.saveList(context, listist)
            }
        }
        // добавляем наблюдателя
        lifecycleOwner.lifecycle.addObserver(observer)

        // и в случае уничтожения активити, удаляем наблюдателя
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // todo Добавим код для сохранения и востановления данных (Конец)
    

// Существующий код  ---------------------------------------------
    Column() {
        InputText(
            send = { string ->
                Log.i("asdf", string)
                list.add(Item(string))
            }
        )
        OutputList(list)
    }
}

// ...  -----------------------------------------------------------

```



