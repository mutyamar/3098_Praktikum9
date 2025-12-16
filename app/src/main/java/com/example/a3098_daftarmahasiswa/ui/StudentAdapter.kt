package com.example.a3098_daftarmahasiswa.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a3098_daftarmahasiswa.databinding.ItemStudentBinding
import com.example.a3098_daftarmahasiswa.db.Student

class StudentAdapter(
    private val list: MutableList<Student>,
    private val onDelete: (Student) -> Unit,
    private val onClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemStudentBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStudentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val student = list[position]
        holder.binding.tvNama.text = student.nama
        holder.binding.tvNim.text = student.nim

        holder.binding.btnDelete.setOnClickListener {
            onDelete(student)
        }

        holder.itemView.setOnClickListener {
            onClick(student)
        }
    }

    fun setData(newList: List<Student>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }
}