package dev.archfoundry.marsphotosapp.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.archfoundry.marsphotosapp.MarsPhotosApplication
import dev.archfoundry.marsphotosapp.data.MarsPhotosRepository
import dev.archfoundry.marsphotosapp.data.NetworkMarsPhotosRepository
//import dev.archfoundry.marsphotosapp.network.MarsApi
import dev.archfoundry.marsphotosapp.network.MarsPhoto
import kotlinx.coroutines.launch
import okio.IOException


class MarsViewModel(private val marsPhotosRepository: MarsPhotosRepository) : ViewModel()  {
    //var marsUiState: String by mutableStateOf("Bienvenidos a esta App")
    var marsUiState: MarsUIState by mutableStateOf(MarsUIState.Loading)
        private set

    init {
        getMarsPhotos()
    }
    fun getMarsPhotos(){
        viewModelScope.launch {
            try {
                //val marsPhotosRepository = NetworkMarsPhotosRepository()
                //val result : List<MarsPhoto> = MarsApi.retrofisService.getPhotos()
                val result : List<MarsPhoto> = marsPhotosRepository.getMarsPhotos()
                // Enviamos la lista completa de fotos al estado Success para que
                // PhotosGridScreen pueda mostrarlas todas en la cuadrícula.
                marsUiState = MarsUIState.Success(result)
            }catch (e: IOException){
                //marsUiState = "Hubo un error: ${e.message}"
                marsUiState = MarsUIState.Error
            }

        }
    }

    fun retryAction(){
        marsUiState = MarsUIState.Loading
        getMarsPhotos()
    }

    companion object{
        // Factory personalizado para construir MarsViewModel con su dependencia (MarsPhotosRepository),
        // ya que ViewModelProvider por defecto solo sabe crear ViewModels sin parámetros.
        val Factory : ViewModelProvider.Factory = viewModelFactory{
            initializer {
                // APPLICATION_KEY recupera la instancia global de MarsPhotosApplication desde CreationExtras
                // para acceder al contenedor de dependencias sin acoplar el ViewModel a la UI.
                val application = (this[APPLICATION_KEY] as MarsPhotosApplication)
                val marsPhotosRepository = application.container.marsPhotosRepository
                MarsViewModel(marsPhotosRepository)
            }
        }
    }

    sealed interface MarsUIState{
        //data class Success(val photos: MarsPhoto): MarsUIState
        data class Success(val photosList: List<MarsPhoto>): MarsUIState
        object Error : MarsUIState
        object Loading: MarsUIState
    }
}