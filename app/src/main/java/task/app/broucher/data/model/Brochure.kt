package task.app.broucher.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Brochure(
    val id: Long,
    val publisher: Publisher,
    val clickUrl: String? = null,
    val brochureImage: String? = null,
    val distance: Double,
    val contentType: String? = null
)
