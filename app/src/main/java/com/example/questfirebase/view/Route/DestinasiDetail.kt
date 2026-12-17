package com.example.questfirebase.view.ControllNavigasi.Route

import com.example.questfirebase.R
import com.example.questfirebase.view.Route.DestinasiNavigasi

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}