// AIGC START
package com.example.loginmvvm.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.loginmvvm.R
import com.example.loginmvvm.data.LoginResult
import com.example.loginmvvm.databinding.ActivityLoginBinding

/**
 * 登录页面Activity
 * 实现MVVM架构的登录界面
 */
class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 初始化数据绑定
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        
        // 初始化ViewModel
        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]
        binding.viewModel = viewModel
        binding.lifecycleOwner = this
        
        // 设置点击监听器
        setupClickListeners()
        
        // 观察数据变化
        observeData()
    }
    
    /**
     * 设置点击监听器
     */
    private fun setupClickListeners() {
        // 登录按钮点击
        binding.btnLogin.setOnClickListener {
            viewModel.login()
        }
        
        // 忘记密码点击
        binding.tvForgotPassword.setOnClickListener {
            showForgotPasswordDialog()
        }
        
        // 用户名输入监听
        binding.etUsername.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                viewModel.clearLoginResult()
            }
        }
        
        // 密码输入监听
        binding.etPassword.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                viewModel.clearLoginResult()
            }
        }
    }
    
    /**
     * 观察数据变化
     */
    private fun observeData() {
        // 观察用户名错误
        viewModel.usernameError.observe(this) { error ->
            binding.tilUsername.error = error
        }
        
        // 观察密码错误
        viewModel.passwordError.observe(this) { error ->
            binding.tilPassword.error = error
        }
        
        // 观察登录结果
        viewModel.loginResult.observe(this) { result ->
            when (result) {
                is LoginResult.Success -> {
                    showSuccessMessage(result.message)
                    // 这里可以跳转到主页面
                    // startActivity(Intent(this, MainActivity::class.java))
                    // finish()
                }
                is LoginResult.Error -> {
                    showErrorMessage(result.message)
                }
                is LoginResult.Loading -> {
                    // 加载状态由isLoading处理
                }
                null -> {
                    // 清除结果
                }
            }
        }
        
        // 观察加载状态
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnLogin.isEnabled = !isLoading
            binding.btnLogin.text = if (isLoading) "登录中..." else "登录"
        }
    }
    
    /**
     * 显示成功消息
     */
    private fun showSuccessMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
    
    /**
     * 显示错误消息
     */
    private fun showErrorMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
    
    /**
     * 显示忘记密码对话框
     */
    private fun showForgotPasswordDialog() {
        android.app.AlertDialog.Builder(this)
            .setTitle("忘记密码")
            .setMessage("请联系管理员重置密码\n\n默认账号：admin\n默认密码：123456")
            .setPositiveButton("确定") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}
// AIGC END