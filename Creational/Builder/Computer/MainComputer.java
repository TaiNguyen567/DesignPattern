package Creational.Builder.Computer;

public class MainComputer {
    public static void main(String[] args){
        Computer computer = new Computer.Builder()
                .buildCPU("Intel core i9 2025")
                .buildRam("Samsung 55000Mhz 32 68")
                .buildStorage("NVMe 1TB")
                .buildScreen("24 Inches L6")
                .build();
        System.out.println(computer.toString());
    }
}
