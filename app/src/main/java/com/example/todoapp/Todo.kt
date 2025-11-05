package com.example.todoapp

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.util.Date

data class Todo(
    var id: Int,
    var title : String,
    var createdAt : Date
)

@RequiresApi(Build.VERSION_CODES.O)
fun getFakeToDo() : List<Todo>{
    return listOf<Todo>(
        Todo(1,"First todo", Date.from(Instant.now())),
        Todo(1,"Second Todo", Date.from(Instant.now())),
        Todo(1,"Third Todo", Date.from(Instant.now())),
        Todo(1,"This will be my forth to do so that i can use it in UI", Date.from(Instant.now())),
    );
}
