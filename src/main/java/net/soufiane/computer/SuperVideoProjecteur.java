package net.soufiane.computer;

public class SuperVideoProjecteur implements VGA,Hdmi{
    @Override
    public void view(byte[] videoData) {
        System.out.println("######### SVP Hdmi ###########");
        System.out.println(new String(videoData));
        System.out.println("######### SVPHdmi ###########");
    }

    @Override
    public void print(String message) {
        System.out.println("######### SVP VGA ##########");
        System.out.println(message);
        System.out.println("######### SVP VGA ##########");
    }
}
