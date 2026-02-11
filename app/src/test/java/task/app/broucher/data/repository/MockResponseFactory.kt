package task.app.broucher.data.repository

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import task.app.broucher.data.model.BroucherResponse
import task.app.broucher.data.model.Embedded
import task.app.broucher.data.model.ContentWrapper

// Creates a mock BroucherResponse with both regular and premium brochures
object MockResponseFactory {
    fun createMockBrochureResponseWithPremium(): BroucherResponse {
        return BroucherResponse(
            embedded = Embedded(
                contents = listOf(
                    // Regular brochure
                    ContentWrapper(
                        contentType = "brochure",
                        content = JsonObject(
                            mapOf(
                                "id" to JsonPrimitive(1),
                                "publisher" to JsonObject(
                                    mapOf(
                                        "name" to JsonPrimitive("Lidl"),
                                        "id" to JsonPrimitive("1"),
                                        "type" to JsonPrimitive("Test")
                                    )),
                                "distance" to JsonPrimitive(1.0),
                                "brochureImage" to JsonPrimitive("588cff0b-42af-47f9-af35-d1a33d2862cd/preview.jpg")
                            )
                        ),
                        placement = "sda"
                    ),
                    // Premium brochure
                    ContentWrapper(
                        contentType = "brochurePremium",
                        content = JsonObject(
                            mapOf(
                                "id" to JsonPrimitive(2),
                                "publisher" to JsonObject(
                                    mapOf(
                                        "name" to JsonPrimitive("Aldi"),
                                        "id" to JsonPrimitive("2"),
                                        "type" to JsonPrimitive("Test")
                                    )
                                ),
                                "distance" to JsonPrimitive(2.0),
                                "brochureImage" to JsonPrimitive("715f601a-740e-4a01-834e-2b1462796a94/preview.jpg")
                            )
                        ),
                        placement = "asdasd"
                    ),
                )
            )
        )
    }
}