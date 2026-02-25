public class Mainforproblem2 {

    public static void main(String[] args){
        SmartDevice mydevice = new SmartDevice("Somebrand", true);
        Hub<SmartDevice> myHub = new Hub<>();
        myHub.statusReport();

        myHub.storeDevice(mydevice);

        myHub.statusReport();
        SmartDevice device = myHub.getDevice();
        System.out.println("Device brand is: " + device.getBrand());
    }
}


