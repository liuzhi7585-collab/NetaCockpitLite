package com.example.cockpitlite.bridge;

import org.json.JSONObject;

/**
 * 极简桥接客户端骨架：
 * - 研发预览阶段使用 mockMode = true，脱离车机即可调试 UI。
 * - 并入 AAMDM/car-workbench 后，将底层调用委托给 IVehicleBridge AIDL 实例即可。
 */
public class VehicleBridgeClient {
    public interface EventListener {
        void onVehicleEvent(String eventJson);
    }

    private boolean mockMode = true;
    private EventListener listener;

    public void setEventListener(EventListener listener) {
        this.listener = listener;
    }

    public void setMockMode(boolean mockMode) {
        this.mockMode = mockMode;
    }

    public String getHalInfo() {
        if (mockMode) {
            return "{\"hal\":\"mock\",\"engine\":\"lite-preview\"}";
        }
        // TODO: 接入 IVehicleBridge.info()
        return "{\"hal\":\"none\"}";
    }

    public boolean writeProperty(long propId, int areaId, String valuesJson) {
        if (mockMode) {
            try {
                if (listener != null) {
                    JSONObject obj = new JSONObject();
                    obj.put("propId", propId);
                    obj.put("areaId", areaId);
                    obj.put("values", valuesJson);
                    listener.onVehicleEvent(obj.toString());
                }
            } catch (Exception ignored) {
            }
            return true;
        }
        // TODO: 接入 IVehicleBridge.writeProp(propId, areaId, valuesJson)
        return false;
    }

    public String execAudio(String op, String arg) {
        if (mockMode) {
            return "{\"ok\":true,\"op\":\"" + op + "\",\"arg\":\"" + arg + "\"}";
        }
        // TODO: 接入 IVehicleBridge.audioExec(op, arg)
        return "{\"ok\":false}";
    }
}
