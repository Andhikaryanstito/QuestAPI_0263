package com.example.questapi_0263.uicontroller.viewmodel

import com.example.questapi_0263.modeldata.DataSiswa

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa> = listOf()) : StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}
