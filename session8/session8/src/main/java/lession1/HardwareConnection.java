package lession1;

public class HardwareConnection {
    private static HardwareConnection instance;
    private HardwareConnection() {
    }

    public static HardwareConnection getInstance() {
        if(instance==null){
            instance=new HardwareConnection();
        }
        return instance;
    }

    public void connect(){
        System.out.println("Da ket noi phan cung");
    }
    public void disconect(){
        System.out.println("Da ngat ket noi");
    }
}
