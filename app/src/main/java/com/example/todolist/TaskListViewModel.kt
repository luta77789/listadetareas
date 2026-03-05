package com.example.todolist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskListViewModel : ViewModel() {

    private val taskListLiveData = MutableLiveData<List<Task>>()

    fun getTaskListLiveData(): LiveData<List<Task>> {
        if (taskListLiveData.value == null) {
            loadTasks()
        }
        return taskListLiveData
    }

    private fun loadTasks() {

        val taskList = mutableListOf<Task>()

        taskList.add(Task("Tarea 1"))
        taskList.add(Task("Tarea 2"))
        taskList.add(Task("Tarea 3"))

        taskListLiveData.value = taskList
    }

    fun updateTaskStatus(position: Int, isCompleted: Boolean) {

        val currentTasks = taskListLiveData.value?.toMutableList() ?: return

        if (position >= 0 && position < currentTasks.size) {

            val task = currentTasks[position]
            currentTasks[position] = Task(task.title, isCompleted)

            taskListLiveData.value = currentTasks
        }
    }
}