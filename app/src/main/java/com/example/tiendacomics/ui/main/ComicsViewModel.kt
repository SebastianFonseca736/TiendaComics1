package com.example.tiendacomics.ui.main

import androidx.lifecycle.*
import com.example.tiendacomics.data.model.Comic
import com.example.tiendacomics.data.repository.ComicsRepository
import kotlinx.coroutines.launch

class ComicsViewModel : ViewModel() {

    private val repository = ComicsRepository()
    private val _comics = MutableLiveData<List<Comic>>()
    val comics: LiveData<List<Comic>> = _comics

    fun getComics() {
        viewModelScope.launch {
            try {
                val response = repository.getComics()
                if (response.isSuccessful) {
                    _comics.postValue(response.body())
                } else {
                    _comics.postValue(emptyList())
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _comics.postValue(emptyList())
            }
        }
    }
}
