package ma.iibdcc;

import ma.iibdcc.computer.*;
import ma.iibdcc.computer.adapter.HdmiVgaAdapter;
import ma.iibdcc.computer.adapter.HdmiVgaAdapterHeritage;

public class Main {
    public static void main(String[] args) {
        UniteCentre uniteCentre = new UniteCentre();
        uniteCentre.setVga(new Ecran());
        uniteCentre.print("Bonjour Ecran");
        uniteCentre.setVga(new VideoProjector());
        uniteCentre.print("Bonjour Video Projector");

        HdmiVgaAdapter hdmiVgaAdapter = new HdmiVgaAdapter();
        hdmiVgaAdapter.setHdmi(new TV());
        uniteCentre.setVga(hdmiVgaAdapter);
        hdmiVgaAdapter.print("Bonjour TV");

        uniteCentre.setVga(new SuperVP());
        uniteCentre.print("Bonjour Super VP");

        HdmiVgaAdapter hdmiVgaAdapter2 = new HdmiVgaAdapter();
        hdmiVgaAdapter2.setHdmi(new SuperVP());
        uniteCentre.setVga(hdmiVgaAdapter2);
        uniteCentre.print("Bonsoir Super VP");

        HdmiVgaAdapterHeritage hdmiVgaAdapterHeritage = new HdmiVgaAdapterHeritage();
        uniteCentre.setVga(hdmiVgaAdapterHeritage);
        hdmiVgaAdapterHeritage.print("Bonjour TV - Héritage");
    }
}