package task.app.broucher.data.respository

import task.app.broucher.data.model.Brochure

interface BrochureRepository {
    suspend fun getAllBrochures(): List<Brochure>
}