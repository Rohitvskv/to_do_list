package com.smvpvtltd.todolist.ViewModel

import com.smvpvtltd.todolist.Model.ToDo


class AppRepository {
    private var todoList = mutableListOf<ToDo>(
//        ToDo("Fix the Door","May 20, 2025", false),
//        ToDo("Fix the Window","May 20, 2025", true),
    )

    fun getListOfToDo(): List<ToDo> {
        return todoList
    }

    fun updateToDo(index: Int, value: Boolean) {
        todoList[index] = todoList[index].copy(isUrget = value)
    }

    fun addNewTask(todo: ToDo) {
        todoList.add(todo)
    }

    fun deleteOneToDo(todelete: ToDo) {
        todoList.remove(todelete)
    }
}