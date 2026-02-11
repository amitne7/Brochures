package task.app.broucher.domain

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import task.app.broucher.data.respository.BrochureRepositoryImpl
import task.app.broucher.data.model.Brochure
import task.app.broucher.data.model.Publisher
import task.app.broucher.data.network.NetworkResult

class GetFilteredBrochuresTest {
    private lateinit var repository: BrochureRepositoryImpl
    private lateinit var getFilteredBrochures: GetFilteredBrochures

    @Before
    fun setup() {
        repository = mock(BrochureRepositoryImpl::class.java)
        getFilteredBrochures = GetFilteredBrochures(repository)
    }

    @Test
    fun `invoke should filter brochures by distance when filter is enabled`() = runBlocking {
        // Arrange
        val mockData = listOf(
            Brochure(id = 1, publisher = Publisher("1", "Lidl"), distance = 0.5, contentType = "brochure"),
            Brochure(id = 2, publisher = Publisher("2", "IKEA"), distance = 10.0, contentType = "brochurePremium")
        )

        `when`(repository.getAllBrochures()).thenReturn(mockData)

        // Act
        val result = getFilteredBrochures.invoke(distanceFilter = true) // filter by <5km

        // Assert
        assertTrue(result is NetworkResult.Success)
        val data = (result as NetworkResult.Success).data
        assertEquals(0.5, data.first().distance)
    }

    @Test
    fun `invoke should return all brochures when distance filter is disabled`() = runBlocking {
        // Arrange
        val mockData = listOf(
            Brochure(id = 1, publisher = Publisher("1", "Lidl"), distance = 0.5, contentType = "brochure"),
            Brochure(id = 2, publisher = Publisher("2", "IKEA"), distance = 10.0, contentType = "brochurePremium")
        )

        `when`(repository.getAllBrochures()).thenReturn(mockData)

        // Act
        val result = getFilteredBrochures.invoke(distanceFilter = false) // no filter

        // Assert
        assertEquals(2, (result as NetworkResult.Success).data.size)
        assertTrue(result is NetworkResult.Success)
    }
    @Test
    fun `invoke should return error when exception occurs`() = runTest {
        val exception = RuntimeException("API Error")
        `when`(repository.getAllBrochures()).thenThrow(exception)

        val result = getFilteredBrochures(false)

        assertTrue(result is NetworkResult.Error)
    }
}