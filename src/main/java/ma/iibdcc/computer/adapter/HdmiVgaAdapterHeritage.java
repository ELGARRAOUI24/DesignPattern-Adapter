package ma.iibdcc.computer.adapter;

import ma.iibdcc.computer.Hdmi;
import ma.iibdcc.computer.TV;
import ma.iibdcc.computer.Vga;

public class HdmiVgaAdapterHeritage extends TV implements Vga {
    @Override
    public void print(String message) {
        System.out.println("================== Start Hdmi Adapter Héritage ===================");
        byte[] data = message.getBytes();
        super.view(data);
        System.out.println("================== End Hdmi Adapter Héritage ===================");
    }
}
