package com.app.zimprofessionals.auth

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.app.zimprofessionals.LiveDataTestUtil
import com.app.zimprofessionals.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test


@ExperimentalCoroutinesApi
class LoginFragmentViewModelTest {

    @get:Rule
    val instantRule = InstantTaskExecutorRule()

    private val authRepository = FakeAuthRepository()

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private val user = User()

    @Test
    fun loginUser_callsLoginResult() = runTest {
        // initialize the viewModel
        val viewModel = LoginFragmentViewModel(authRepository)

        //when
        viewModel.login(user)

        //then
        assertThat(LiveDataTestUtil.getValue(viewModel.loginResult).token, `is`(TOKEN))
        assertThat(LiveDataTestUtil.getValue(viewModel.loginResult).expiration, `is`(EXPIRATION))
    }

    @Test
    fun loginUser_callsErrorResult() = runTest {
        // initialize the repository
        val viewModel = LoginFragmentViewModel(authRepository)

        //setReturnError
        authRepository.shouldReturnError = true

        // when
        viewModel.login(user)

        //then
        assertThat(LiveDataTestUtil.getValue(viewModel.errorResult), `is`(EXCEPTION))
    }

}