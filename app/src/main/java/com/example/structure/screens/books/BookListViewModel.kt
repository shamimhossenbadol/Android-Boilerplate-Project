package com.example.structure.screens.books

import androidx.lifecycle.ViewModel
import com.example.structure.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BookListViewModel @Inject constructor(
    authRepository: AuthRepository
) : ViewModel() {
}