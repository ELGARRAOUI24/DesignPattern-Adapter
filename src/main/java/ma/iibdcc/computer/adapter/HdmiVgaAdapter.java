package ma.iibdcc.computer.adapter;

import ma.iibdcc.computer.Hdmi;
import ma.iibdcc.computer.Vga;

public class HdmiVgaAdapter implements Vga {
    private Hdmi hdmi;
    @Override
    public void print(String message) {
        System.out.println("================== Start Hdmi Adapter ===================");
        byte[] data = message.getBytes();
        hdmi.view(data);
        System.out.println("================== End Hdmi Adapter ===================");
    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }
}
