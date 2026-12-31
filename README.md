# 哪吒极简座舱（Neta Cockpit Lite）

基于开源仓库 **[AAMDM/car-workbench](https://github.com/AAMDM/car-workbench)**（`GPL-3.0`）架构设计的精简、高颜值车机 UI 启动包。
界面与体验克制哲学参考公开的「哪吒智行（NETASMART）」设计理念（低干扰、本地优先、只留驾驶常用信息），**不包含任何闭源/收费包代码或鉴权逻辑**。

## 一、目录说明
- `ui-preview/neta-lite-cockpit.html`：独立可交互的车机 UI 原型（浏览器双击即开，含深浅色主题切换、车模热区控车、行程采样曲线、哨兵六步整备、方向盘按键映射与 `IVehicleBridge` 模拟日志）。
- `android-skeleton/IVehicleBridgeContract.md`：与 `AAMDM/car-workbench` 对应的 Binder / HAL 接口契约速查表。
- `android-skeleton/VehicleBridgeClient.java`：精简 Java 客户端骨架，支持 `Mock` / `Real` 切换。
- `.gitignore`：已排除 `*.keystore`、`*.apk` 等敏感/构建产物。

## 二、精简策略（保留 vs 砍掉）
| 分类 | 内容 |
| :--- | :--- |
| **保留（核心）** | `IVehicle@2.0` 属性读写与 `ON_CHANGE` 订阅、车况仪表（SOC/续航/胎压）、高频车控卡片（大灯/后视镜/锁车/充电口/尾门）、智能场景开关（哨兵、自动大灯、充电关灯、下雨关窗、冰箱维持）、四路基础记录仪（非智驾包车型）、方向盘 `evdev` 按键自定义、双屏显示（`displayId 1` / `user 10`）、轻量应用冻结 |
| **砍掉（肥肉）** | 54 MB 加密 `payload.bin`、收费飞地鉴权、WebRTC 远程视频流（6.8 MB）、RNNoise 降噪（5.5 MB）、YOLOv11n AI 检测（5.0 MB）、4 MB 单体 Web 打包垃圾、屏保/搞笑音效、Windows/Mac `jansi` 依赖残留 |

## 三、推送到你自己的 GitHub 仓库
```bash
# 1. 在 GitHub 上新建一个空仓库（建议先选 Private），例如 neta-cockpit-lite
# 2. 解压本压缩包进入目录后执行：
git init
git add .
git commit -m "init: Neta Cockpit Lite UI prototype & car-workbench bridge skeleton"
git branch -M main
git remote add origin https://github.com/<你的用户名>/neta-cockpit-lite.git
git push -u origin main
```

## 四、合规提示
- `AAMDM/car-workbench` 使用 **GPL-3.0** 协议：个人自用随意；如公开发布修改后的 APK，请保留原作者署名并同步开源对应代码。
- 带「智驾」包的哪吒车型，据 `car-workbench` README 说明，哨兵模式与四路行车记录仪不可用，其余车控功能正常。
