package com.example.questfirebase0253.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.repositori.RepositorySiswa
import com.example.questfirebase0253.view.route.DestinasiDetail
import kotlinx.coroutines.launch

sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    private val idSiswa: Long =
        checkNotNull(savedStateHandle.get<String>(DestinasiDetail.itemIdArg)).toLong()

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                val siswa = repositorySiswa.getSatuSiswa(idSiswa)
                if (siswa != null) StatusUIDetail.Success(siswa) else StatusUIDetail.Error
            } catch (e: Exception) {
                StatusUIDetail.Error
            }
        }
    }

    suspend fun hapusSatuSiswa() {
        repositorySiswa.hapusSatuSiswa(idSiswa)
    }
}
