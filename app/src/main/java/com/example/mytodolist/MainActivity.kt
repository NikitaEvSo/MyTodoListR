package com.example.mytodolist

import android.content.Context
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.mytodolist.ui.theme.MyTodoListTheme
import java.util.UUID
import androidx.core.content.edit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyTodoListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(innerPadding)
                }
            }
        }
    }
}
data class Item(
    val text: String,
    val id: String = UUID.randomUUID().toString()
)


@Composable
fun ToDoItem(
    item: Item,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(2.dp)
            .clip(RoundedCornerShape(topStartPercent = 10, topEndPercent = 10, bottomEndPercent = 20, bottomStartPercent = 20))
            .background(Color(109, 246, 127, 255))
            .padding(8.dp)
            , verticalAlignment = Alignment.CenterVertically
    ) {
        Text(

            text = item.text,
            modifier = Modifier.weight(1f),
            fontSize = 18.sp,
            softWrap = true,


        )
        Button(onClick = onDelete
            ) {
            Text(text = "X",
                textAlign = TextAlign.Center,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}


@Composable
fun InputText(send: (String) -> Unit) {
    var inputText by rememberSaveable { mutableStateOf("") }

    Row {
        TextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Введи текст здесь") },
            modifier = Modifier.weight(1f).clip(shape = RoundedCornerShape(topStartPercent = 30, topEndPercent = 0))
        )

        Button(
            onClick = {
                if (inputText.isNotBlank()) {
                    send(inputText)
                    inputText = ""
                }
            },
            modifier = Modifier.clip(shape = RoundedCornerShape(topEndPercent = 20)).background(color = Color(
                102,
                79,
                163,
                255
            )
            ).padding(bottom = 8.dp)
        ) {
            Text("ADD")
        }
    }
}




@Composable
fun OutputList(
    list: List<Item>,
    onDelete: (Item) -> Unit
) {
    LazyColumn(modifier = Modifier.padding(bottom = 10.dp).clip(shape  = RoundedCornerShape(topEndPercent = 0, topStartPercent = 0, bottomStartPercent = 5, bottomEndPercent = 5)).background(color = Color(
        42,
        128,
        0,
        255
    )
    )) {
        items(
            items = list,
            key = { it.id }
        ) { item ->
            ToDoItem(
                item = item,
                onDelete = { onDelete(item) }
            )
        }
    }
}



@Composable
fun MainScreen(padding: PaddingValues) {

    val list = remember { mutableStateListOf<Item>() }
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current


    LaunchedEffect(Unit) {
        list.addAll(TodoStorage.loadList(context))
    }


    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                TodoStorage.saveList(context, list)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Column(
        modifier = Modifier
            .padding(padding)
            .padding(16.dp)
    ) {

        InputText { text ->
            list.add(Item(text = text))
        }

        OutputList(
            list = list,
            onDelete = { item ->
                list.remove(item)
            }
        )
    }
}






@Preview(showBackground = true)
@Composable
fun PreviewsMainScreen() {
    MainScreen(PaddingValues(16.dp))
}
const val PREF_NAME = "lab_prefs"
const val KEY_ITEMS = "items"

object TodoStorage {

    fun saveList(context: Context, list: List<Item>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        val sb = StringBuilder()
        list.forEach {
            sb.append(it.text.replace("\n", " "))
                .append("\n")
        }

        prefs.edit { putString(KEY_ITEMS, sb.toString()) }
    }

    fun loadList(context: Context): MutableList<Item> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_ITEMS, "") ?: ""

        val result = mutableListOf<Item>()

        if (raw.isNotEmpty()) {
            raw.split("\n").forEachIndexed { index, text ->
                if (text.isNotBlank()) {
                    result.add(Item(text = text, id = index.toString()))
                }
            }
        }
        return result
    }
}
