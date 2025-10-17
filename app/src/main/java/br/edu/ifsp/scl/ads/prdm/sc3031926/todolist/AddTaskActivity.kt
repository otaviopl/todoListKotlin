package br.edu.ifsp.scl.ads.prdm.sc3031926.todolist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.ads.prdm.sc3031926.todolist.databinding.ActivityAddTaskBinding
import com.google.android.material.snackbar.Snackbar

class AddTaskActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TASK = "br.edu.ifsp.scl.ads.prdm.sc3031926.EXTRA_TASK"
    }

    private lateinit var binding: ActivityAddTaskBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val title = binding.edtTitle.text.toString().trim()
            val desc = binding.edtDesc.text.toString().trim()

            if (title.isEmpty()) {
                Snackbar.make(binding.root, "Digite um título", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // cria objeto Task
            val task = Task(title, desc, done = false)

            // coloca na Intent de resultado
            val resultIntent = Intent().apply {
                putExtra(EXTRA_TASK, task)
            }
            setResult(RESULT_OK, resultIntent)

            // fecha a Activity e volta para MainActivity
            finish()
        }
    }
}
