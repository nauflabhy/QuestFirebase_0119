package com.example.questfirebase.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase.R
import com.example.questfirebase.modeldata.Siswa
import com.example.questfirebase.repositori.RepositorySiswa
import com.example.questfirebase.view.route.DestinasiDetail
import com.example.questfirebase.view.route.SiswaTopAppBar
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repositorySiswa: RepositorySiswa,
    private val siswaId: Long
) : ViewModel() {
    var siswaState by mutableStateOf<Siswa?>(null)
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            isLoading = true
            try {
                val list = repositorySiswa.getDataSiswa()
                siswaState = list.find { it.id == siswaId }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    siswaId: Long,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    repositorySiswa: RepositorySiswa
) {
    val viewModel = remember { DetailViewModel(repositorySiswa, siswaId) }

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiDetail.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (viewModel.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                val siswa = viewModel.siswaState
                if (siswa != null) {
                    Column(
                        modifier = Modifier
                            .padding(dimensionResource(id = R.dimen.padding_large))
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large)),
                                verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_small))
                            ) {
                                Text(text = "${stringResource(R.string.nama)}: ${siswa.nama}", style = MaterialTheme.typography.titleLarge)
                                Text(text = "${stringResource(R.string.alamat)}: ${siswa.alamat}", style = MaterialTheme.typography.titleMedium)
                                Text(text = "${stringResource(R.string.telpon)}: ${siswa.telpon}", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Data siswa tidak ditemukan.")
                    }
                }
            }
        }
    }
}
