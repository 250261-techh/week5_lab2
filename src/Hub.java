public class Hub <T>{
    private T device;
    public void storeDevice(T t){
        this.device=t;


    }

    public T getDevice(){
        return this.device;
    }
    public void statusReport() {
        if (this.device != null) {
            System.out.println("Connected");
        } else {
            System.out.println("No device connected.");
        }

}
