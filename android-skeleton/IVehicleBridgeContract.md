# IVehicleBridge 接口契约速查（对齐 AAMDM/car-workbench）

以下方法签名整理自公开仓库 `AAMDM/car-workbench` 的 `aidl/com/example/vehiclespeed/IVehicleBridge.aidl` 与 `IVehicleEventCallback.aidl`：

## 1. App → Root 引擎（`IVehicleBridge.aidl`）
- `getMode()` / `setMode(int mode)`：读写驾驶模式
- `getRawProp(long propId, int areaId)`：泛化读取任意 `IVehicle@2.0` 原始属性
- `writeProp(long propId, int areaId, String valuesJson)`：写入 `int32Values` / `floatValues`
- `info()`：探测服务端 HAL 状态（`"hal": "real" | "mock" | "failing" | "none"`, `pid`）
- `subscribe(String propsJson, IVehicleEventCallback cb)` / `unsubscribe()`：订阅/退订 HAL 原生 `ON_CHANGE` 事件推送（无轮询）
- `audioExec(String op, String arg)`：音频域 `com.hozonauto.hardware.dsp@1.0::IHzAudioControl` 控制（如 `setPersonalAVAS:1`）
- `startEngine()` / `stopEngine()` / `engineStatus()`：常驻 root 规则引擎生命周期管理
- `addRule` / `removeRule` / `setRuleEnabled` / `listRules` / `triggerRule`：自动化场景规则引擎
- `startKeyCapture()` / `stopKeyCapture()`：方向盘按键 `evdev` 捕获
- `fsFind` / `fsRm` / `shell(String cmd)`：受控文件操作与 root shell（应用冻结 `pm`、权限 `appops`）

## 2. Root 引擎 → App 反向回调（`IVehicleEventCallback.aidl`）
- `onEvent(String json)`：推送属性变化事件
- `onPlay(String path, int usage)`：音频播放回调
- `onTts(String text, int priority)`：TTS 播报回调

## 应用管理与四分组权限命令（参考哪吒智行，通过 `IVehicleBridge.shell()` / 无线 ADB 执行）
- **第三方 APK 静默安装**：`pm install -r --user 0 /data/local/tmp/lan-install.apk && rm -f /data/local/tmp/lan-install.apk`
- **应用强行停止 / 冻结 / 解冻 / 卸载**：
  - `am force-stop --user <uid> <pkg>`
  - `pm disable-user --user <uid> <pkg>` / `pm enable --user <uid> <pkg>`
  - `pm uninstall --user <uid> <pkg>`
- **运行时 & 开发级权限**：`pm grant|revoke --user <uid> <pkg> android.permission.<PERM>`
- **特殊权限 (AppOps)**：`appops set --user <uid> <pkg> SYSTEM_ALERT_WINDOW|WRITE_SETTINGS|REQUEST_INSTALL_PACKAGES|GET_USAGE_STATS|RUN_IN_BACKGROUND|PROJECT_MEDIA allow|ignore`
- **电池优化白名单**：`dumpsys deviceidle whitelist +<pkg>` / `-<pkg>`
