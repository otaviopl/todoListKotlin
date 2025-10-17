package br.edu.ifsp.scl.ads.prdm.sc3031926.todolist
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Task (
    val title: String,
    val description: String,
    val done: Boolean = false
) : Parcelable