# Android MVVM 登录UI项目

## 项目简介
这是一个基于MVVM架构的Android登录界面项目，展示了现代Android开发的最佳实践。

## 技术栈
- **架构模式**: MVVM (Model-View-ViewModel)
- **开发语言**: Kotlin
- **UI框架**: Material Design 3
- **数据绑定**: Data Binding + View Binding
- **响应式编程**: LiveData + ViewModel
- **依赖注入**: 手动依赖注入（可扩展为Dagger/Hilt）

## 项目结构
```
app/
├── src/main/
│   ├── java/com/example/loginmvvm/
│   │   ├── data/
│   │   │   └── LoginRepository.kt          # 数据仓库层
│   │   └── ui/
│   │       ├── LoginActivity.kt            # 视图层
│   │       └── LoginViewModel.kt           # 视图模型层
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_login.xml          # 登录界面布局
│   │   ├── values/
│   │   │   ├── colors.xml                  # 颜色资源
│   │   │   ├── strings.xml                 # 字符串资源
│   │   │   └── themes.xml                  # 主题样式
│   │   └── drawable/                       # 图标资源
│   └── AndroidManifest.xml
└── build.gradle                            # 应用级构建配置
```

## 功能特性

### 1. 用户界面
- 现代化的Material Design 3设计
- 响应式布局，支持不同屏幕尺寸
- 美观的卡片式登录表单
- 动态错误提示和加载状态

### 2. 输入验证
- 用户名长度验证（至少3个字符）
- 密码长度验证（至少6个字符）
- 实时错误提示
- 输入框焦点管理

### 3. 用户体验
- 加载状态指示器
- 成功/失败消息提示
- 忘记密码功能
- 平滑的动画效果

### 4. 架构优势
- **分离关注点**: UI逻辑与业务逻辑分离
- **可测试性**: ViewModel可独立测试
- **可维护性**: 清晰的代码结构
- **可扩展性**: 易于添加新功能

## 使用方法

### 测试账号
- 用户名: `admin`
- 密码: `123456`

### 运行项目
1. 使用Android Studio打开项目
2. 同步Gradle文件
3. 连接Android设备或启动模拟器
4. 点击运行按钮

## 核心组件说明

### LoginViewModel
- 管理登录状态和用户输入
- 处理业务逻辑和验证
- 与Repository交互获取数据
- 通过LiveData通知UI更新

### LoginRepository
- 模拟网络请求
- 处理数据验证逻辑
- 返回登录结果

### LoginActivity
- 处理用户交互
- 观察ViewModel数据变化
- 更新UI状态
- 显示提示消息

## 扩展建议

1. **网络层**: 集成Retrofit进行真实API调用
2. **依赖注入**: 使用Dagger/Hilt管理依赖
3. **导航**: 添加Navigation Component
4. **存储**: 集成Room数据库保存用户信息
5. **安全**: 添加生物识别登录
6. **测试**: 添加单元测试和UI测试

## 开发环境要求
- Android Studio Arctic Fox或更高版本
- JDK 8或更高版本
- Android SDK API 24+
- Kotlin 1.9.0+

## 许可证
MIT License