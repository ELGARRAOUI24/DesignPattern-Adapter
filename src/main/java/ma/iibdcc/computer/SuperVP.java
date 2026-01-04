package ma.iibdcc.computer;

public class SuperVP implements Vga, Hdmi {
    @Override
    public void view(byte[] data) {
        String message = new String(data);
        System.out.println("==================== Start SuperVP Hdmi =========================");
        System.out.println(message);
        System.out.println("==================== End SuperVP Hdmi =========================");
    }

    @Override
    public void print(String message) {
        System.out.println("==================== Start SuperVP Vga =========================");
        System.out.println(message);
        System.out.println("==================== End SuperVP Vga =========================");
    }
}
