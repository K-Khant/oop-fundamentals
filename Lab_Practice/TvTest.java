public class TvTest{
    public static void main(String[] args) {
        Tv tv1 = new Tv();
        Tv tv2 = new Tv("Samsung", 55);

        tv1.turnOn();
        System.out.println(tv1.getStatus());

        tv1.setChannel(25);
        System.out.println(tv1.getStatus());

        tv1.volumeUp();
        tv1.volumeUp();
        tv1.volumeUp();
        System.out.println(tv1.getStatus());

        tv1.channelUp();
        tv1.channelUp();
        tv1.channelUp();
        tv1.channelUp();
        tv1.channelUp();
        System.out.println(tv1.getStatus());

        tv1.turnOff();
        System.out.println(tv1.getStatus());

        tv1.setChannel(110);
        System.out.println(tv1.getStatus());

        tv2.turnOn();
        System.out.println(tv2.getStatus());

        tv2.setChannel(119);
        System.out.println(tv2.getStatus());


        tv2.channelUp();
        tv2.channelUp();
        System.out.println(tv2.getStatus());


        tv2.setVolume(7);
        System.out.println(tv2.getStatus());


        tv2.volumeUp();
        tv2.volumeUp();
        tv2.volumeUp();
        System.out.println(tv2.getStatus());

        System.out.println(tv1.toString());
        System.out.println(tv2.toString());

        

        
    }
}