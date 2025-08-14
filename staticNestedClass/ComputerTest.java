package staticNestedClass;

public class ComputerTest {

    public static void main(String[] args) {
        Computer computer = new Computer("HP","ABCD","WINDOWS");
        //computer.displayInfo(); NOT ACCEESIBLE AS IT IS PRESENT INSIDE THE NESTED CLASS
        computer.getOs().displayInfo();


        Computer.USB usb1 = new Computer.USB("USB TYPE C");
        Computer.USB usb2 = new Computer.USB("USB TYPE A");

        usb1.displayInfo();
        usb2.displayInfo();
    }
}
