package com.netacockpit.lite.audio;

/**
 * 车外大喇叭解除限速 & 解锁/锁车提示音联动骨架
 * 依托 car-workbench 的 IVehicleBridge（IVehicle@2.0 + IHzAudioControl@1.0）
 */
public class ExternalSpeakerController {
    private boolean speedLimitUnlocked = false;
    private String unlockTonePath = "/sdcard/NetaCockpit/tones/unlock_scifi.wav";
    private String lockTonePath = "/sdcard/NetaCockpit/tones/lock_cyber.wav";

    public void setSpeedLimitUnlocked(boolean unlocked) {
        this.speedLimitUnlocked = unlocked;
        // TODO: 接入实车 IVehicleBridge 对应的车外扬声器限速解除属性 ID
    }

    public boolean isSpeedLimitUnlocked() {
        return speedLimitUnlocked;
    }

    public void onVehicleLockStateChanged(boolean locked) {
        if (!speedLimitUnlocked) return;
        String tone = locked ? lockTonePath : unlockTonePath;
        // TODO: 通过 IHzAudioControl@1.0 切到外部扬声器通道并播放 tone
        playExternalTone(tone);
    }

    private void playExternalTone(String filePath) {
        // 实车接入 IHzAudioControl 外放通道后播放本地 WAV/MP3
    }
}
