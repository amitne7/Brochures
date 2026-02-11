package task.app.broucher.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class BroucherResponse(
    @SerialName("_embedded")
    val embedded: Embedded
)
