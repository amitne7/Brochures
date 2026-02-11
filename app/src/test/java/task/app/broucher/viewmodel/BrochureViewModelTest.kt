package task.app.broucher.viewmodel

import app.cash.turbine.test
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest

import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import task.app.broucher.data.error.ErrorMapper
import task.app.broucher.data.error.ErrorType
import task.app.broucher.domain.GetFilteredBrochures
import task.app.broucher.data.model.Brochure
import task.app.broucher.data.model.Publisher
import task.app.broucher.data.network.NetworkResult

import java.util.concurrent.Flow

class BrochureViewModelTest {

    private lateinit var viewModel: BrochureViewModel
    private lateinit var getFilteredBrochures: GetFilteredBrochures
    private val dispatcher = StandardTestDispatcher()

    private val brochureList = listOf(
        Brochure(
            id = 1034324,
            publisher = Publisher("DE-1013", "Lidl", "RETAILER"),
            clickUrl = "",
            brochureImage = "preview1.jpg",
            distance = 2.0,
            contentType = "brochure"
        ),
        Brochure(
            id = 2456234,
            publisher = Publisher("DE-1024", "REWE", "RETAILER"),
            clickUrl = "",
            brochureImage = "preview2.jpg",
            distance = 10.0,
            contentType = "brochure"
        )
    )

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        getFilteredBrochures = mock(GetFilteredBrochures::class.java)

    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `should emit Loading then Success when getFilteredBrochures returns data`() = runTest {
        `when`(getFilteredBrochures.invoke(false)).thenReturn(NetworkResult.Success(brochureList))
        viewModel = BrochureViewModel(getFilteredBrochures)
        viewModel.uiState.test {
            dispatcher.scheduler.advanceUntilIdle() // Wait for init load

            val first = awaitItem()
            assertTrue(first is NetworkResult.Loading)

            val second = awaitItem()
            assertTrue(second is NetworkResult.Success)
            assertEquals(2, (second as NetworkResult.Success).data.size)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `should emit Loading then Error when getFilteredBrochures returns error`() = runTest {
        // Mock repository to return Error
        `when`(getFilteredBrochures.invoke(false)).thenReturn(NetworkResult.Error(ErrorType.Unknown))

        viewModel = BrochureViewModel(getFilteredBrochures)

        viewModel.uiState.test {
            dispatcher.scheduler.advanceUntilIdle() // Wait for init load

            val first = awaitItem()
            assertTrue(first is NetworkResult.Loading)

            val second = awaitItem()
            assertTrue(second is NetworkResult.Error)
            assertEquals(ErrorType.Unknown, (second as NetworkResult.Error).error)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `toggleDistanceFilter should emit Loading then Success with filtered data`() = runTest {
        `when`(getFilteredBrochures.invoke(false)).thenReturn(NetworkResult.Success(brochureList))
        viewModel = BrochureViewModel(getFilteredBrochures)
        viewModel.uiState.test {
            dispatcher.scheduler.advanceUntilIdle() // Wait for init load

            // Mock repository for toggle (distanceFilter = true)
            `when`(getFilteredBrochures.invoke(true))
                .thenReturn(NetworkResult.Success(brochureList.sortedBy { it.distance }))

            viewModel.toggleDistanceFilter()
            dispatcher.scheduler.advanceUntilIdle() // Wait for toggle load

            // First emission after toggle is Loading
            val loading = awaitItem()
            assertTrue(loading is NetworkResult.Loading)

            // Next is Success with sorted data
            val success = awaitItem()
            assertTrue(success is NetworkResult.Success)
            val sorted = (success as NetworkResult.Success).data
            assertEquals(2.0, sorted.first().distance,0.0001)

            cancelAndIgnoreRemainingEvents()
        }
    }
}
