package net.soufiane.computer;

public class TV implements Hdmi{

    @Override
    public void view(byte[] videoData) {
        System.out.println("**********TV************");
        System.out.println(new String(videoData));
        System.out.println("**********TV************");
    }
}
