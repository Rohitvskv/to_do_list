package com.smvpvtltd.todolist


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todoapp_jetpack.ui.theme.ToDoApp
import com.smvpvtltd.todolist.View.AddNewToDoScreen
import com.smvpvtltd.todolist.View.ToDoListScreen
import com.smvpvtltd.todolist.ViewModel.ToDoViewModel

class MainActivity : ComponentActivity() {
    lateinit var vm: Lazy<ToDoViewModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            vm = viewModels<ToDoViewModel>()
            ToDoApp {
                MyApp(vm)
            }
        }
    }
}

@Composable
fun MyApp(vm: Lazy<ToDoViewModel>) {
    var navController = rememberNavController()
    NavHost(navController = navController, startDestination = "ListOfTodos") {
        composable("ListOfTodos") {
            ToDoListScreen(navController, vm.value.stateList, onswitch = { id, value ->
                vm.value.updateOneTask(id, value)
            }, ondelete = { todeletetask ->
                vm.value.deleteOneTask(todeletetask)
            })
        }
        composable("AddNewTodo") {
            AddNewToDoScreen(navController, onSave = { toadd ->
                vm.value.addNewTask(toadd)
            })
        }
    }
}

