package com.app.zimprofessionals.auth

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.app.zimprofessionals.LiveDataTestUtil
import com.app.zimprofessionals.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class RegisterFragmentViewModelTest {
    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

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
    fun signUpUser_callsSignUpResult() {
        val viewModel = RegisterFragmentViewModel(authRepository)

        //when
        viewModel.signUp(user)

        //then
        assertThat(
            LiveDataTestUtil.getValue(viewModel.signUpResult).token,
            `is`(TOKEN)
        )
        assertThat(
            LiveDataTestUtil.getValue(viewModel.signUpResult).expiration,
            `is`(EXPIRATION)
        )
    }

    @Test
    fun signUpUser_callsErrorResult() {
        val viewModel = RegisterFragmentViewModel(authRepository)

        authRepository.shouldReturnError = true
        //when
        viewModel.signUp(user)

        //then
        assertThat(
            LiveDataTestUtil.getValue(viewModel.errorResult),
            `is`(EXCEPTION)
        )
    }

}