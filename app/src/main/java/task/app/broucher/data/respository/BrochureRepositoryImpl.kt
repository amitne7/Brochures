package task.app.broucher.data.respository

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement
import task.app.broucher.data.remote.ApiService
import task.app.broucher.data.model.BroucherResponse
import task.app.broucher.data.model.Brochure
import javax.inject.Inject

/** Repository implementation to fetch and map brochures from API */
class BrochureRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val json: Json
) : BrochureRepository {
    /** Fetches all brochures and maps them to [Brochure] objects */
    override suspend fun getAllBrochures(): List<Brochure> {
        val response: BroucherResponse = apiService.getBrouchers()

        // Filter by contentType and decode JSON into Brochure
        return response.embedded.contents.mapNotNull {
            wrapper -> when(wrapper.contentType) {
            "brochure", "brochurePremium" -> json.decodeFromJsonElement<Brochure>(wrapper.content)
                .copy(contentType = wrapper.contentType)
            else -> null
            }
        }
    }
}