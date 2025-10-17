package com.coceracia.myapplication

import android.graphics.Paint
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class TaskAdapter(private val taskList: MutableList<Task>,
    private val onComplete: (Task) -> Unit,
    private val onDelete: (Task) -> Unit): RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {
    class TaskViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val title = itemView.findViewById<TextView>(R.id.tvTaskTitle)
        val pos = itemView.findViewById<TextView>(R.id.tvTaskPosition)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]
        holder.title.text = task.title
        holder.pos.text = "$position - "

        holder.itemView.setOnLongClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.menu_task, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                val p = holder.bindingAdapterPosition
                val t = taskList[position]
                when (item.itemId) {
                    R.id.complete -> onComplete(t)
                    R.id.delete -> onDelete(t)
                }
                true
            }

            popup.show()
            true
        }

        if (task.completed) {
            holder.title.paintFlags = holder.title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.pos.paintFlags = holder.pos.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.title.paintFlags = holder.title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.title.setTypeface(null, Typeface.NORMAL)
            holder.pos.paintFlags = holder.pos.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.pos.setTypeface(null, Typeface.NORMAL)
        }
    }

    override fun getItemCount(): Int {
        return taskList.size
    }
}