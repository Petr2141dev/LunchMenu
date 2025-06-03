package com.gusto.lunchmenu

import com.gusto.lunchmenu.domain.model.Weekday
import com.gusto.lunchmenu.domain.repository.ILunchMenuRepository
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test


@OptIn(ExperimentalCoroutinesApi::class)
class GetFormattedLunchMenuUseCaseTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: ILunchMenuRepository
    private lateinit var useCase: GetFormattedLunchMenuUseCase

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val fakeData = listOf(
            listOf("Meal 1", "Meal 2", "Meal 3", "Meal 4", "Meal 5"),
            listOf("Meal 6", "Meal 7", "Meal 8", "Meal 9", "Meal 10")
        )
        repository = FakeLunchMenuRepository(fakeData)
        useCase = GetFormattedLunchMenuUseCase(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun returnsFormattedWeeklyMenuCorrectly() = runTest(testDispatcher) {
        val result = useCase().first()

        assertEquals(2, result.size)

        val week1 = result[0]
        assertEquals(1, week1.weekNumber)
        assertEquals("Meal 1", week1.lunches[0].meal)
        assertEquals(Weekday.Monday, week1.lunches[0].day)

        val week2 = result[1]
        assertEquals(2, week2.weekNumber)
        assertEquals("Meal 6", week2.lunches[0].meal)
        assertEquals(Weekday.Monday, week2.lunches[0].day)
    }

    class FakeLunchMenuRepository(
        private val data: List<List<String>>
    ) : ILunchMenuRepository {
        override fun getLunchMenu(): Flow<List<List<String>>> {
            return flowOf(data)
        }
    }

}