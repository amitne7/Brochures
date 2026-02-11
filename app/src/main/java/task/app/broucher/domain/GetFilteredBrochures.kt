package task.app.broucher.domain

import task.app.broucher.data.error.ErrorMapper
import task.app.broucher.data.respository.BrochureRepository
import task.app.broucher.data.model.Brochure
import task.app.broucher.data.network.NetworkResult
import javax.inject.Inject

/**
 * Fetches brochures from repository.
 * Applies distance filter if requested.
 * Wraps result in NetworkResult: Success or Error.
 */
class GetFilteredBrochures @Inject constructor(private val repository: BrochureRepository) {
    suspend operator fun invoke(distanceFilter: Boolean = false): NetworkResult<List<Brochure>> {
        return try {
            val brochure = repository.getAllBrochures()
                .let { list ->
                    if (distanceFilter) list.filter { it.distance <= 5.0 } else list
                }
            NetworkResult.Success(brochure)
        } catch (e: Exception) {
            NetworkResult.Error(ErrorMapper.map(e))
        }
    }
}