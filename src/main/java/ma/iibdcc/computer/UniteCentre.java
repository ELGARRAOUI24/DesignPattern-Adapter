package ma.iibdcc.computer;

public class UniteCentre {
    private Vga vga;

    public void print(String message){
        System.out.println("================= Start Unite Centre ===================");
        vga.print(message);
        System.out.println("================= End Unite Centre ===================");
        System.out.println("******************************************************");
    }

    public void setVga(Vga vga) {
        this.vga = vga;
    }
}
