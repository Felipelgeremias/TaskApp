package com.example.taskapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskapp.adapter.TaskAdapter
import com.example.taskapp.model.Task

class MainActivity : AppCompatActivity() {

    private val tasks = mutableListOf<Task>()
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etDesc = findViewById<EditText>(R.id.etDesc)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)

        taskAdapter = TaskAdapter(tasks)
        rvTasks.adapter = taskAdapter
        rvTasks.layoutManager = LinearLayoutManager(this)

        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val desc = etDesc.text.toString()

            if (name.isNotEmpty() && desc.isNotEmpty()) {
                tasks.add(Task(name, desc))
                taskAdapter.notifyItemInserted(tasks.size - 1)
                etName.text.clear()
                etDesc.text.clear()
            }
        }
    }
}