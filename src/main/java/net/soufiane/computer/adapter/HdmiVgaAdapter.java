package net.soufiane.computer.adapter;

import net.soufiane.computer.Hdmi;
import net.soufiane.computer.VGA;

public class HdmiVgaAdapter implements VGA {

    private Hdmi hdmi;
    @Override
    public void print(String message) {
        hdmi.view(message.getBytes());
        System.out.println("=========Adapter========");

    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }
}
