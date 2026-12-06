package dev.archfoundry.marsphotosapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dev.archfoundry.marsphotosapp.R
import dev.archfoundry.marsphotosapp.network.MarsPhoto

@Composable
fun HomeScreen(marsUiState: MarsViewModel.MarsUIState, retryEntry : ()->Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        when(marsUiState){
            is MarsViewModel.MarsUIState.Loading -> LoadingScreen(Modifier.fillMaxSize())
            //is MarsViewModel.MarsUIState.Success -> ResultScreen(marsUiState.photos)
            //is MarsViewModel.MarsUIState.Success -> MarsPhotoCard(marsUiState.photos)
            is MarsViewModel.MarsUIState.Success -> PhotosGridScreen(marsUiState.photosList, modifier = Modifier.fillMaxSize())
            is MarsViewModel.MarsUIState.Error -> ErrorScreen(modifier = Modifier.fillMaxSize(), retryEntry = retryEntry)
        }
        //ResultScreen(marsUiState)
    }
}

@Composable
fun PhotosGridScreen(photosList: List<MarsPhoto>, modifier: Modifier = Modifier) {
    // LazyVerticalGrid renderiza solo las tarjetas visibles en pantalla para ahorrar memoria
    // y adapta automáticamente el número de columnas según un mínimo de 150.dp por celda.
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.padding(horizontal = 4.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        // Asignamos photo.id como key única para que Compose identifique cada tarjeta
        // y evite recomposiciones innecesarias al hacer scroll.
        items(items = photosList, key = { photo -> photo.id }) { photo ->
            MarsPhotoCard(
                photo = photo,
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth()
                    .aspectRatio(1.5f)
            )
        }
    }
}


@Composable
fun MarsPhotoCard(photo: MarsPhoto, modifier: Modifier = Modifier) {
    // AsyncImage (de Coil) descarga la imagen de forma asíncrona sin bloquear la UI
    // y muestra loading_img mientras carga o ic_broken_image si falla la descarga.
    Card(modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)){
        AsyncImage(
            model = photo.imgSrc,
            contentDescription = null,
            modifier = modifier.fillMaxSize(),
            error = painterResource(R.drawable.ic_broken_image),
            placeholder = painterResource(R.drawable.loading_img),
            contentScale = ContentScale.Crop
        )
    }
    Text(photo.imgSrc)
}

@Composable
fun ErrorScreen(modifier: Modifier, retryEntry: () -> Unit) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.ic_connection_error),
            contentDescription = null
        )
        Text("Error ...", modifier= Modifier.padding(16.dp))
        Button(onClick = retryEntry) {
            Text("Reintentar")
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Centramos vertical y horizontalmente el indicador y el texto de carga
        // para que la interfaz muestre feedback claro mientras llegan los datos.
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Indicador circular nativo de Material 3; reemplaza la función sin implementar
            // que provocaba un NotImplementedError al iniciar en el estado Loading.
            CircularProgressIndicator()
            Text(text = "Cargando", modifier = Modifier.padding(top = 8.dp))
        }
    }
}


@Composable
fun ResultScreen(text: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = text)
    }
}