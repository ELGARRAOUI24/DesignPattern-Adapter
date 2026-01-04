package ma.iibdcc.computer;

public class VideoProjector implements Vga{
    @Override
    public void print(String message) {
        System.out.println("==================Start Video Projector ==================");
        System.out.println(message);
        System.out.println("================== End Video Projector ==================");
    }
}
