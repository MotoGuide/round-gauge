# Round Gauge 手机端 App

原项目 Round Gauge 的 `phone/` 目录（Android 配套 App），仅收录手机端源码，用于 GitHub Actions 构建安装包。

- **系统要求**：Android 12+（fork 将 minSdk 从 33 放宽到 32 兼容 MuMu 模拟器；原版要求 13+），版本 0.1-android12
- **作用**：BLE 连接 Round Gauge 圆屏仪表（Waveshare ESP32-S3-Touch-AMOLED-1.75 固件），推送手机定位、读取 Google Maps 通知里的转向指令（中英文）、SD 卡无地图时从 OpenFreeMap 拉取瓦片经 BLE 下发给仪表；内置 Demo drive 演示路线
- **代码**：纯 Java，零第三方依赖

## 安装

下载 [Releases](../../releases/latest) 里的 `RoundGauge-*.apk` 直接安装。

## 构建

GitHub Actions 自动构建（`.github/workflows/build.yml`，推 `v*` 标签自动发 Release），本地构建：

```sh
./gradlew assembleDebug
# 产物：app/build/outputs/apk/debug/app-debug.apk
```

## 许可

[MIT](LICENSE)（The Round Gauge authors）。第三方部分见 [THIRD_PARTY.md](THIRD_PARTY.md)：演示路线数据 © OpenStreetMap contributors（ODbL 1.0），Gradle wrapper（Apache License 2.0）。
