package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.Siswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch

sealed interface DetailUiSiswa {
    data object Loading : DetailUiSiswa
    data object Error : DetailUiSiswa
    data class Success(val siswa: Siswa) : DetailUiSiswa
}

class DetailViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var detailUiSiswa: DetailUiSiswa by mutableStateOf(DetailUiSiswa.Loading)
        private set

    fun loadSiswa(idSiswa: Long) {
        viewModelScope.launch {
            detailUiSiswa = DetailUiSiswa.Loading
            detailUiSiswa = try {
                val siswa = repositorySiswa.getSatuSiswa(idSiswa)
                if (siswa != null) {
                    DetailUiSiswa.Success(siswa)
                } else {
                    DetailUiSiswa.Error
                }
            } catch (e: Exception) {
                DetailUiSiswa.Error
            }
        }
    }
}