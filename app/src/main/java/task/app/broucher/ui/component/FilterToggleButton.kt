package task.app.broucher.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable

@Composable
fun FilterToggleButton(
    isChecked: Boolean,
    onToggle: () -> Unit
) {
    IconButton(onClick = onToggle) {
        if (isChecked) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Distance filter ON"
            )
        } else {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Distance filter OFF"
            )
        }
    }
}