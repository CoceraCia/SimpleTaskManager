package com.coceracia.myapplication

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val rv = findViewById<RecyclerView>(R.id.RecyclerView)
        val etNewTask = findViewById<EditText>(R.id.etNewTask)
        val btn = findViewById<AppCompatButton>(R.id.btnAddTask)

        var taskList = mutableListOf<Task>()

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = TaskAdapter(taskList, onComplete = {
            task -> task.completed = true
            rv.adapter?.notifyDataSetChanged()
        }, onDelete = {
            task -> taskList.remove(task)
            rv.adapter?.notifyDataSetChanged()
        })

        btn.setOnClickListener {
            taskList.add(Task(etNewTask.text.toString(), false))
            etNewTask.text.clear()
            rv.adapter?.notifyItemInserted(taskList.size - 1)
            rv.scrollToPosition(taskList.size - 1)
        }
    }
}