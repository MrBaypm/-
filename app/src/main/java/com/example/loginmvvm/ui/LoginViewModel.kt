// AIGC START
package com.example.loginmvvm.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loginmvvm.data.LoginRepository
import com.example.loginmvvm.data.LoginResult
import kotlinx.coroutines.launch

/**
 * 登录页面的ViewModel
 * 负责处理登录相关的业务逻辑
 */
class LoginViewModel : ViewModel() {
    
    private val loginRepository = LoginRepository()
    
    // 用户名输入
    private val _username = MutableLiveData<String>()
    val username: LiveData<String> = _username
    
    // 密码输入
    private val _password = MutableLiveData<String>()
    val password: LiveData<String> = _password
    
    // 登录状态
    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult
    
    // 是否正在加载
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    // 用户名错误信息
    private val _usernameError = MutableLiveData<String?>()
    val usernameError: LiveData<String?> = _usernameError
    
    // 密码错误信息
    private val _passwordError = MutableLiveData<String?>()
    val passwordError: LiveData<String?> = _passwordError
    
    /**
     * 更新用户名
     */
    fun updateUsername(username: String) {
        _username.value = username
        clearUsernameError()
    }
    
    /**
     * 更新密码
     */
    fun updatePassword(password: String) {
        _password.value = password
        clearPasswordError()
    }
    
    /**
     * 执行登录
     */
    fun login() {
        val usernameValue = _username.value ?: ""
        val passwordValue = _password.value ?: ""
        
        // 清除之前的错误信息
        clearErrors()
        
        // 验证输入
        if (!validateInput(usernameValue, passwordValue)) {
            return
        }
        
        // 设置加载状态
        _isLoading.value = true
        _loginResult.value = LoginResult.Loading
        
        // 执行登录
        viewModelScope.launch {
            loginRepository.login(usernameValue, passwordValue).observeForever { result ->
                _isLoading.value = false
                _loginResult.value = result
            }
        }
    }
    
    /**
     * 验证输入
     */
    private fun validateInput(username: String, password: String): Boolean {
        var isValid = true
        
        if (username.isEmpty()) {
            _usernameError.value = "请输入用户名"
            isValid = false
        } else if (username.length < 3) {
            _usernameError.value = "用户名至少3个字符"
            isValid = false
        }
        
        if (password.isEmpty()) {
            _passwordError.value = "请输入密码"
            isValid = false
        } else if (password.length < 6) {
            _passwordError.value = "密码至少6个字符"
            isValid = false
        }
        
        return isValid
    }
    
    /**
     * 清除用户名错误
     */
    private fun clearUsernameError() {
        _usernameError.value = null
    }
    
    /**
     * 清除密码错误
     */
    private fun clearPasswordError() {
        _passwordError.value = null
    }
    
    /**
     * 清除所有错误
     */
    private fun clearErrors() {
        _usernameError.value = null
        _passwordError.value = null
    }
    
    /**
     * 清除登录结果
     */
    fun clearLoginResult() {
        _loginResult.value = null
    }
}
// AIGC END