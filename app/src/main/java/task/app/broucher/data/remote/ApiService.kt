package task.app.broucher.data.remote

import retrofit2.http.GET
import task.app.broucher.data.model.BroucherResponse


/** Retrofit API service to fetch brochures */
interface ApiService {

    /** Fetches the list of brochures from shelf.json endpoint */
    @GET("shelf.json")
    suspend fun getBrouchers() : BroucherResponse
}