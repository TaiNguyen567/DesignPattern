//package Structural.bridge.remote;
//
//public class MainRemote {
//    public static void main(String[] args) {
//        testDevice(new TV());
//        System.out.println("\n-----------------------------------\n");
//        testDevice(new Radio());
//    }
//
//    public static void testDevice(Device device) {
//        System.out.println("Tests with basic remote.");
//        Remote basicRemote = new Remote(device);
//        basicRemote.togglePower(); // Bật thiết bị
//        basicRemote.volumeUp();
//        basicRemote.channelUp();
//        device.printStatus(); // Thêm một hàm để in trạng thái cho dễ theo dõi
//
//        System.out.println("\nTests with advanced remote.");
//        AdvancedRemote advancedRemote = new AdvancedRemote(device);
//        advancedRemote.volumeUp();
//        advancedRemote.mute();
//        advancedRemote.togglePower(); // Tắt thiết bị
//        device.printStatus();
//    }
//}
//
//// Để hàm printStatus() hoạt động, bạn cần thêm nó vào interface Device
//// và triển khai trong TV và Radio.
//
//// Trong Device.java thêm:
//// void printStatus();
//
//// Trong TV.java thêm:
///*
//@Override
//public void printStatus() {
//    System.out.println("====================================");
//    System.out.println("| I'm TV set.");
//    System.out.println("| I'm " + (on ? "enabled" : "disabled"));
//    System.out.println("| Current volume is " + volume + "%");
//    System.out.println("| Current channel is " + channel);
//    System.out.println("====================================\n");
//}
//*/
//
//// Trong Radio.java thêm:
///*
//@Override
//public void printStatus() {
//    System.out.println("====================================");
//    System.out.println("| I'm Radio.");
//    System.out.println("| I'm " + (on ? "enabled" : "disabled"));
//    System.out.println("| Current volume is " + volume + "%");
//    System.out.println("| Current channel is " + channel);
//    System.out.println("====================================\n");
//}
//*/