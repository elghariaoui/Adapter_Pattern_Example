package net.soufiane.computer.adapter;

import net.soufiane.computer.Hdmi;
import net.soufiane.computer.TV;
import net.soufiane.computer.VGA;

public class HdmiVgaAdapterHeritage extends TV implements VGA {

    //adapter par heritage
    @Override
    public void print(String message) {
        super.view(message.getBytes());
        System.out.println("====Adapter Heritage====");

    }


}
