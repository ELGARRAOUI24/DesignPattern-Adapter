package ma.iibdcc.computer;

public class Ecran implements Vga{
    @Override
    public void print(String message) {
        System.out.println("============== Start Ecran ======================");
        System.out.println(message);
        System.out.println("============== End Ecran ======================");
    }
}
