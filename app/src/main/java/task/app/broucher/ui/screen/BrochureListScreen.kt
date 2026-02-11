package task.app.broucher.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import task.app.broucher.R
import task.app.broucher.data.error.ErrorType
import task.app.broucher.data.network.NetworkResult
import task.app.broucher.ui.component.BrochureListItem
import task.app.broucher.ui.component.CustomTopBar
import task.app.broucher.ui.component.ErrorView
import task.app.broucher.ui.component.LoadingView

import task.app.broucher.viewmodel.BrochureViewModel


@Composable
fun BrochureListScreen(
    viewModel: BrochureViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val distanceFilter by viewModel.distanceFilter.collectAsState()
    Scaffold(
        topBar = {
            CustomTopBar(
                distanceFilter,
                onFilterClick = {viewModel.toggleDistanceFilter()}
            )
        },
        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when(val state = uiState) {
                is NetworkResult.Loading -> {
                    LoadingView()
                }
                is NetworkResult.Success -> {
                    BrochureListItem(brochures = state.data, modifier = Modifier.padding(8.dp))
                }
                is NetworkResult.Error -> {
                    val errorMessage = when(state.error) {
                        ErrorType.Network -> stringResource(R.string.error_network)
                        ErrorType.Unauthorized -> stringResource(R.string.error_unauthorized)
                        ErrorType.Forbidden -> stringResource(R.string.error_forbidden)
                        ErrorType.NotFound -> stringResource(R.string.error_not_found)
                        ErrorType.Server -> stringResource(R.string.error_server)
                        ErrorType.Parsing -> stringResource(R.string.error_parsing)
                        ErrorType.Unknown -> stringResource(R.string.error_unknown)
                    }
                    ErrorView(message = errorMessage)
                }
            }
        }
    }

}