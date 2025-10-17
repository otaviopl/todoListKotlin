package br.edu.ifsp.scl.ads.prdm.sc3031926.todolist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.edu.ifsp.scl.ads.prdm.sc3031926.todolist.databinding.ItemTaskBinding

class TaskAdapter(private val items: List<Task>) :
    RecyclerView.Adapter<TaskAdapter.VH>() {

    inner class VH(val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val task = items[position]
        holder.binding.txtTitle.text = task.title
        holder.binding.txtDesc.text = task.description ?: ""
        holder.binding.checkDone.isChecked = task.done
    }

    override fun getItemCount() = items.size
}
