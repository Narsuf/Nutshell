package org.n27.nutshell.detail.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras

class DetailViewModelFactory(
    private val assistedFactory: DetailViewModel.Factory,
    private val key: String
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T =
        assistedFactory.create(key, extras.createSavedStateHandle()) as T
}
