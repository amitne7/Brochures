package task.app.broucher.data.repository

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.*
import retrofit2.HttpException
import task.app.broucher.data.remote.ApiService
import task.app.broucher.data.respository.BrochureRepositoryImpl
import task.app.broucher.data.model.Brochure
import java.sql.Wrapper


class BrochureRepositoryImplTest {
    private lateinit var repository: BrochureRepositoryImpl
    private lateinit var apiService: ApiService
    private val json = Json { ignoreUnknownKeys = true }

    @Before
    fun setup() {
        apiService = mock(ApiService::class.java)
        repository = BrochureRepositoryImpl(apiService, json)
    }
    @Test
    fun `getBrochures should map brochure and brochurePremium correctly`() = runBlocking {
        val mockResponse = MockResponseFactory.createMockBrochureResponseWithPremium()
        `when`(apiService.getBrouchers()).thenReturn(mockResponse)

        val result: List<Brochure> = repository.getAllBrochures()

        // Verify that we got both brochure and brochurePremium
        assertTrue(result.any { it.contentType == "brochure" })
        assertTrue(result.any { it.contentType == "brochurePremium" })

        // Check basic fields of the first brochure
        val firstBrochure = result.first { it.contentType == "brochure" }
        assertEquals("Lidl", firstBrochure.publisher.name)
        assertTrue(firstBrochure.brochureImage?.contains("preview.jpg") == true)

        // Check basic fields of the first brochurePremium
        val premiumBrochure = result.first { it.contentType == "brochurePremium" }
        assertEquals("Aldi", premiumBrochure.publisher.name)
        assertTrue(premiumBrochure.brochureImage?.contains("715f601a-740e-4a01-834e-2b1462796a94") == true)
    }

    @Test(expected = HttpException::class)
    fun `getBanners should throw HttpException when api fails`() = runTest {
        `when`(apiService.getBrouchers()).thenThrow(HttpException::class.java)
        repository.getAllBrochures()
    }
}