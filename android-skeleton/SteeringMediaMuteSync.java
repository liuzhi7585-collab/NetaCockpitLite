package com.netacockpit.lite.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.SystemClock;
import android.view.KeyEvent;

/**
 * 方向盘切歌 + 静音联动暂停/恢复（防误播状态机）
 * 核心原则：
 * 1. 绝不发送盲目的 KEYCODE_MEDIA_PLAY_PAUSE 翻转指令，只发显式 PAUSE / PLAY；
 * 2. 按下静音键时，仅当 AudioManager.isMusicActive() 为 true 才发 PAUSE 并置 pausedByMute = true；
 * 3. 解除静音时，仅当 pausedByMute == true 才发 PLAY 恢复，彻底杜绝“未放歌按静音反而开播”的 bug。
 */
public class SteeringMediaMuteSync {
    private final AudioManager audioManager;
    private boolean pausedByMute = false;

    public SteeringMediaMuteSync(Context context) {
        this.audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
    }

    /** 在监听到车机静音状态变化（或方向盘静音键回调）时调用 */
    public synchronized void onMuteStateChanged(boolean isMutedNow) {
        if (isMutedNow) {
            boolean musicPlaying = audioManager != null && audioManager.isMusicActive();
            if (musicPlaying) {
                dispatchMediaKey(KeyEvent.KEYCODE_MEDIA_PAUSE);
                pausedByMute = true;
            } else {
                // 本来就没放歌：只静音，绝不发送任何播放/暂停键
                pausedByMute = false;
            }
        } else {
            if (pausedByMute) {
                pausedByMute = false;
                dispatchMediaKey(KeyEvent.KEYCODE_MEDIA_PLAY);
            }
            // pausedByMute == false 时什么都不做，彻底杜绝误播
        }
    }

    /** 方向盘下一首 / 上一首，同时清零静音接管标记 */
    public synchronized void onNextTrack() {
        pausedByMute = false;
        dispatchMediaKey(KeyEvent.KEYCODE_MEDIA_NEXT);
    }

    public synchronized void onPreviousTrack() {
        pausedByMute = false;
        dispatchMediaKey(KeyEvent.KEYCODE_MEDIA_PREVIOUS);
    }

    /** 当用户在静音期间手动切歌或手动点播放/暂停时调用，避免状态错乱 */
    public synchronized void clearPausedByMuteFlag() {
        pausedByMute = false;
    }

    private void dispatchMediaKey(int keyCode) {
        if (audioManager == null) return;
        long now = SystemClock.uptimeMillis();
        audioManager.dispatchMediaKeyEvent(new KeyEvent(now, now, KeyEvent.ACTION_DOWN, keyCode, 0));
        audioManager.dispatchMediaKeyEvent(new KeyEvent(now, now, KeyEvent.ACTION_UP, keyCode, 0));
    }
}
