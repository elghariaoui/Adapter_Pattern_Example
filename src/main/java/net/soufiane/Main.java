package net.soufiane;

import net.soufiane.computer.*;
import net.soufiane.computer.adapter.HdmiVgaAdapter;
import net.soufiane.computer.adapter.HdmiVgaAdapterHeritage;

public class Main {
    public static void main(String[] args) {

        UniteCentrale uniteCentrale = new UniteCentrale();
        uniteCentrale.setVga(new Ecran());
        uniteCentrale.print("Hello !");
        uniteCentrale.setVga(new VideoProjecteur());
        uniteCentrale.print("Bonjour  !");

        //adapateur HDMI vers VGA basé sur la comosition
        // ajout d'un autre périphérique HDMI

        HdmiVgaAdapter hdmiVgaAdapter = new HdmiVgaAdapter();
        hdmiVgaAdapter.setHdmi(new TV());
        uniteCentrale.setVga(hdmiVgaAdapter);
        uniteCentrale.print("Salut !");

        // ajout d'un autre périphérique HDMI
        HdmiVgaAdapter hdmiVgaAdapter1 = new HdmiVgaAdapter();
        hdmiVgaAdapter1.setHdmi(new SuperVideoProjecteur());
        uniteCentrale.setVga(hdmiVgaAdapter1);
        uniteCentrale.print("Coucou !");


        //adapateur HDMI vers VGA basé sur l'héritage
        HdmiVgaAdapterHeritage hdmiVgaAdapterHeritage = new HdmiVgaAdapterHeritage();
        uniteCentrale.setVga(hdmiVgaAdapterHeritage);
        uniteCentrale.print("Hey !");
    }
}