package com.smvpvtltd.todolist.ViewModel


import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.smvpvtltd.todolist.Model.ToDo

class ToDoViewModel : ViewModel() {

    var repo = AppRepository()

    var stateList = mutableStateListOf<ToDo>().apply {
        addAll(repo.getListOfToDo())
    }

    fun addNewTask(todo: ToDo) {
        repo.addNewTask(todo)
        stateList.add(todo)
    }

    fun updateOneTask(index: Int, value: Boolean) {
        repo.updateToDo(index, value)
        stateList[index] = stateList[index].copy(isUrget = value)
    }

    fun deleteOneTask(todo: ToDo) {
        repo.deleteOneToDo(todo)
        stateList.remove(todo)
    }


}