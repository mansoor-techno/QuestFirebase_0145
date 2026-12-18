package com.example.questfirebase0253.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase0253.modeldata.DetailSiswa
import com.example.questfirebase0253.modeldata.UIStateSiswa
import com.example.questfirebase0253.modeldata.toDataSiswa
import com.example.questfirebase0253.modeldata.toUiStateSiswa
import com.example.questfirebase0253.repositori.RepositorySiswa
import com.example.questfirebase0253.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Long =
        checkNotNull(savedStateHandle.get<String>(DestinasiEdit.itemIdArg)).toLong()

    init {
        viewModelScope.launch {
            repositorySiswa.getSatuSiswa(idSiswa)?.let {
                uiStateSiswa = it.toUiStateSiswa(isEntryValid = true)
            }
        }
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    suspend fun editSatuSiswa() {
        if (validasiInput(uiStateSiswa.detailSiswa)) {
            repositorySiswa.editSatuSiswa(idSiswa, uiStateSiswa.detailSiswa.toDataSiswa())
        }
    }
}
