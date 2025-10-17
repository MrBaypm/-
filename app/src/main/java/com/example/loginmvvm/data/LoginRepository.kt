// AIGC START
package com.example.loginmvvm.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

/**
 * 登录数据仓库
 * 负责处理登录相关的数据操作
 */
class LoginRepository {
    
    /**
     * 模拟登录验证
     * @param username 用户名
     * @param password 密码
     * @return 登录结果
     */
    fun login(username: String, password: String): LiveData<LoginResult> {
        val result = MutableLiveData<LoginResult>()
        
        // 模拟网络请求延迟
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            when {
                username.isEmpty() -> {
                    result.value = LoginResult.Error("用户名不能为空")
                }
                password.isEmpty() -> {
                    result.value = LoginResult.Error("密码不能为空")
                }
                username == "admin" && password == "123456" -> {
                    result.value = LoginResult.Success("登录成功！")
                }
                else -> {
                    result.value = LoginResult.Error("用户名或密码错误")
                }
            }
        }, 1000)
        
        return result
    }
}

/**
 * 登录结果密封类
 */
sealed class LoginResult {
    data class Success(val message: String) : LoginResult()
    data class Error(val message: String) : LoginResult()
    object Loading : LoginResult()
}
// AIGC END