package com.example.questapi_0263.uicontroller.viewmodel

import com.example.questapi_0263.modeldata.DataSiswa

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)
