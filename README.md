# gxu_innovation_mobile

> 西大创新后台管理系统移动端 —— 岩体微震监测系统 Android 客户端

## 项目简介

本项目是广西大学（GXU）创新后台管理系统的移动端应用，主要用于**岩体微震监测**场景下的数据展示、告警推送与日常报表管理。通过对接后端 RESTful API，实时呈现微震波形、设备状态、历史告警及信号分析结果，并借助小米推送（MiPush）实现告警消息的实时下发，配套前台服务播放告警提示音，保障监测人员及时响应。

## 功能特性

- **用户登录**：基于 Token 的登录鉴权，登录态自动续期与失效处理
- **监测主页**：卡片式工作台，快速进入各功能模块
- **微震波形**：分页拉取波形摘要列表，支持按产品 / 设备 / 时间区间筛选，查看单条波形详情
- **历史告警**：告警列表浏览，告警等级与详情展示
- **设备状态**：产品—设备树形结构展示，在线 / 离线状态一览
- **信号分析**：
  - 信号计数率（Count Rate）趋势图
  - 信号活跃度（Liveness）趋势图
  - 岩体破裂能量（Rock Crack Energy）统计图
- **日报管理**：PDF 日报在线浏览、本地上传
- **告警提示**：前台服务 + 告警音循环播放，告警等级联动
- **消息推送**：集成小米推送（MiPush），后台接收告警消息并拉起应用

## 技术栈

| 类别 | 技术 / 库 | 版本 |
| --- | --- | --- |
| 语言 | Java | 1.8 |
| 构建 | Android Gradle Plugin | 4.2.2 |
| UI | AndroidX AppCompat / Material | 1.2.0 |
| 导航 | Navigation Fragment / UI | 2.3.0 |
| 网络 | Retrofit + OkHttp | 2.9.0 |
| 解析 | Gson Converter | 2.0.2 |
| 事件总线 | EventBus | 3.1.1 |
| 视图绑定 | ButterKnife | 10.2.1 |
| 图表 | MPAndroidChart | v3.1.0 |
| 列表适配器 | BaseRecyclerViewAdapterHelper | 2.9.50 |
| PDF 查看 | android-pdf-viewer | 2.8.2 |
| 选择器 | Android-PickerView | 3.2.7 |
| 下拉刷新 | Phoenix | 1.2.3 |
| 状态栏 | status-bar-compat | 0.7 |
| 推送 | MiPush SDK Client | 4.0.2 |

## 环境要求

- **Android Studio** 2025.3 及以上
- **Gradle**：项目自带 `gradlew` / `gradlew.bat` 包装器
- **JDK**：1.8
- **最低 SDK**：22（Android 5.1）
- **目标 SDK**：29（Android 10）
- **编译 SDK**：29

## 目录结构

```
.
├── app/
│   ├── libs/
│   │   └── MiPush_SDK_Client_4_0_2.jar        # 小米推送 SDK
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/gxu/innovation_danger_rock_mseism/
│       │   ├── app/                            # Application、全局常量
│       │   ├── data/
│       │   │   ├── bean/                       # 业务实体
│       │   │   ├── request/                    # 请求体
│       │   │   └── response/                   # 响应体
│       │   ├── event/                          # EventBus 事件
│       │   ├── model/                          # 数据模型（MVVM 的 Model）
│       │   ├── network/                        # Retrofit 接口、拦截器、管理类
│       │   ├── receiver/                       # MiPush 消息接收器
│       │   ├── service/                        # 告警前台服务
│       │   ├── ui/
│       │   │   ├── activity/                   # 各功能页面
│       │   │   ├── adapter/                    # 列表适配器
│       │   │   ├── fragment/                   # 监测 / 账户 Fragment
│       │   │   └── widget/                     # 自定义控件
│       │   ├── util/                           # AES、时间等工具类
│       │   └── viewmodel/                      # ViewModel
│       └── res/                                # 布局、drawable、values 等资源
├── build.gradle                                # 根构建脚本
├── settings.gradle
└── gradle.properties
```

## 架构说明

项目采用 **MVVM 思路** 分层组织：

- `network` 层通过 `RetrofitManager` 单例初始化 Retrofit，`TokenRequestInterceptor` 统一注入 Token；
- `model` / `viewmodel` 负责数据获取与业务逻辑封装，回调结果通过 `EventBus` 分发；
- `ui` 层 Activity / Fragment 仅负责视图展示与交互；
- `service.AlertService` 作为前台服务常驻，接收 `AlertSoundStateEvent` 控制告警音播放。

## 后端接口

接口 BaseUrl（见 [RetrofitManager.java](app/src/main/java/com/gxu/innovation_danger_rock_mseism/network/RetrofitManager.java)）：

```
http://139.224.28.1:8080
```

主要接口（见 [IMSeismAPI.java](app/src/main/java/com/gxu/innovation_danger_rock_mseism/network/IMSeismAPI.java)）：

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/home/mseism/wave` | 波形摘要列表 |
| GET | `/api/home/mseism/product_device_list` | 产品—设备列表 |
| GET | `/api/home/mseism/history_alert` | 历史告警 |
| GET | `/api/home/mseism/wave/single` | 单条波形详情 |
| GET | `/api/home/mseism/activity` | 信号活跃度 |
| GET | `/api/home/mseism/countrate` | 信号计数率 |
| GET | `/api/home/mseism/countRockCrackEnergy` | 岩体破裂能量统计 |

## 快速开始

1. **克隆项目**

   ```bash
   git clone <repo-url>
   cd Danger_rock_mseism_gxu_innovation_mobile-main
   ```

2. **配置本地 SDK 路径**

   在项目根目录创建或修改 `local.properties`，指向本地 Android SDK：

   ```properties
   sdk.dir=D:\\Android\\Sdk
   ```

3. **使用 Android Studio 打开**

   - 选择项目根目录打开，等待 Gradle 同步完成
   - Maven 仓库已配置阿里云镜像，国内网络可直接同步

4. **运行**

   - 连接 Android 设备（≥ Android 5.1）或启动模拟器
   - 点击 `Run 'app'` 编译安装

5. **打包 Release**

   ```bash
   ./gradlew assembleRelease
   ```

   产物位于 `app/build/outputs/apk/release/`。

## 权限说明

| 权限 | 用途 |
| --- | --- |
| `INTERNET` / `ACCESS_NETWORK_STATE` / `ACCESS_WIFI_STATE` | 网络请求与状态判断 |
| `READ_PHONE_STATE` | MiPush 设备注册 |
| `VIBRATE` | 告警振动 |
| `FOREGROUND_SERVICE` | 告警前台服务常驻 |
| `READ/WRITE_EXTERNAL_STORAGE` | 日报 PDF 读写（legacy storage） |
| `REORDER_TASKS` | 告警拉起应用至前台 |
| `MIPUSH_RECEIVE` | 接收小米推送消息 |

## 配置项

- **MiPush APP_ID / APP_KEY**：见 [GxuInnovationApplication.java](app/src/main/java/com/gxu/innovation_danger_rock_mseism/app/GxuInnovationApplication.java)
- **后端 BaseUrl**：见 [RetrofitManager.java](app/src/main/java/com/gxu/innovation_danger_rock_mseism/network/RetrofitManager.java)，默认 `http://139.224.28.1:8080`，调试可切换为局域网地址
- **应用 ID**：`com.gxu.innovation_danger_rock_mseism`

## 备注

- 当前 `usesCleartextTraffic="true"`，明文流量策略在生产环境建议关闭并启用 HTTPS。
- `targetSdkVersion` 仍为 29，后续如需上架需按目标 API 要求升级并适配分区存储等策略。
