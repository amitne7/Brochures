package task.app.broucher.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement


@Serializable
data class ContentWrapper(
    val placement: String,
    val contentType: String,
    val content: JsonElement
)
