package task.app.broucher.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import task.app.broucher.R
import coil.compose.AsyncImage
import task.app.broucher.data.model.Brochure

@Composable
fun BrochureItem(
    brochure: Brochure,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(4.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {

        // Image
        AsyncImage(
            model = brochure.brochureImage,
            contentDescription = brochure.publisher.name,
            placeholder = painterResource(R.drawable.ic_launcher_foreground),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(if (brochure.contentType == "brochurePremium") 220.dp else 170.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Publisher name
        Text(
            text = brochure.publisher.name,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        // Optional: Badge for new content
//        banner.contentBadges.firstOrNull()?.let { badge ->
//            Spacer(modifier = Modifier.height(4.dp))
//            Text(
//                text = badge.name.uppercase(),
//                style = MaterialTheme.typography.labelSmall,
//                color = MaterialTheme.colorScheme.primary,
//                modifier = Modifier.padding(horizontal = 8.dp)
//            )
//        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}
