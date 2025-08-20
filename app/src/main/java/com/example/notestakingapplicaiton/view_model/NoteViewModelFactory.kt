package com.example.notestakingapplicaiton.view_model

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.notestakingapplicaiton.repository.NoteRepository

class NoteViewModelFactory(val app : Application, private var noteRepository: NoteRepository)
    : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NoteViewModel(app,noteRepository) as T
    }
}