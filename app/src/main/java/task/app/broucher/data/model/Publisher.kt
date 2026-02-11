package task.app.broucher.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Publisher(
    val id: String,
    val name: String,
    val type: String? = null
)
