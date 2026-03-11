package com.example.taskapp.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskapp.R
import com.example.taskapp.model.Task

class TaskAdapter(private val tasks: MutableList<Task>) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvTaskName)
        val tvDesc: TextView = view.findViewById(R.id.tvTaskDesc)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnComplete: Button = view.findViewById(R.id.btnComplete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.tvName.text = task.name
        holder.tvDesc.text = task.description

        if (task.isCompleted) {
            holder.tvStatus.text = "Concluída"
            holder.tvStatus.setTextColor(Color.GREEN)
            holder.btnComplete.visibility = View.GONE
        } else {
            holder.tvStatus.text = "Pendente"
            holder.tvStatus.setTextColor(Color.RED)
            holder.btnComplete.visibility = View.VISIBLE
        }

        holder.btnComplete.setOnClickListener {
            task.isCompleted = true
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = tasks.size
}