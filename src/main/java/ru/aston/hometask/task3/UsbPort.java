package ru.aston.hometask.task3;

public interface UsbPort {
    void connectUsb();
}

class TypeCDevice {
    public void connectTypeC() {
        System.out.println("Подключено устройство Type-C.");
    }
}

class TypeCToUsbAdapter implements UsbPort {
    private final TypeCDevice device;

    public TypeCToUsbAdapter(TypeCDevice device) {
        this.device = device;
    }

    @Override
    public void connectUsb() {
        device.connectTypeC();
    }
}