package task.app.broucher.ui.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import task.app.broucher.data.model.Brochure

@Composable
fun BrochureListItem(
    brochures: List<Brochure>,
    modifier: Modifier = Modifier
) {
    val noOfColumns = if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT) 2 else 3

    LazyVerticalGrid(
        columns = GridCells.Fixed(noOfColumns),
        modifier = modifier.fillMaxSize()
    ) {
        items(
            items = brochures,
            span = {
                if (it.contentType == "brochurePremium") {
                    GridItemSpan(maxLineSpan)
                }  else {
                    GridItemSpan(1)
                }
            }
        ) {
            BrochureItem(it)
        }
    }
}