class BluetoothKeyboardExecutor {

    public static void main(String[] args) {

        String brand = BluetoothKeyboard.getBrand();
        String manufacturer = BluetoothKeyboard.getManufacturer();
        String model = BluetoothKeyboard.getModel();
        String modelName = BluetoothKeyboard.getModelName();
        String batteries = BluetoothKeyboard.getBatteries();
        String compatibleDevices = BluetoothKeyboard.getCompatibleDevices();
        String specialFeatures = BluetoothKeyboard.getSpecialFeatures();
        String powerSource = BluetoothKeyboard.getPowerSource();
        String batteryType = BluetoothKeyboard.getBatteryType();
        String connectorType = BluetoothKeyboard.getConnectorType();

        System.out.println("The brand is : " + brand);
        System.out.println("The manufacturer is : " + manufacturer);
        System.out.println("The model is : " + model);
        System.out.println("The model name is : " + modelName);
        System.out.println("The batteries required are : " + batteries);
        System.out.println("The compatible devices are : " + compatibleDevices);
        System.out.println("The special features are : " + specialFeatures);
        System.out.println("The power source is : " + powerSource);
        System.out.println("The battery cell composition is : " + batteryType);
        System.out.println("The connector type is : " + connectorType);
    }
}
