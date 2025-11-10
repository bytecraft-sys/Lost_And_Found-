package com.example.studentportal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LostItemViewModel : ViewModel() {

    private val repo = FirebaseRepository()

    private val _items = MutableStateFlow<List<LostItem>>(emptyList())
    val items: StateFlow<List<LostItem>> = _items

    fun loadItems() {
        viewModelScope.launch {
            _items.value = repo.getLostItems()
        }
    }

    fun uploadItem(item: LostItem, imageBytes: ByteArray) {
        viewModelScope.launch {
            repo.uploadItem(item, imageBytes)
            loadItems()
        }
    }

    fun claimItem(id: String, name: String) {
        viewModelScope.launch {
            repo.claimItem(id, name)
            loadItems()
        }
    }
}
