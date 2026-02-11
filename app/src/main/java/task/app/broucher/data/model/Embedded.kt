package task.app.broucher.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Embedded(
    val contents: List<ContentWrapper>
)
