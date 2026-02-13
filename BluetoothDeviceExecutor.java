class BluetoothDeviceExecutor{
	public static void main(String[] args){
	boolean ref = BluetoothDevice.onOrOff();
	System.out.println("the BluetoothDevice is onOrOff:" + ref);
	BluetoothDevice.increaseVolume();   
        BluetoothDevice.decreaseVolume();
	}


}