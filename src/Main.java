import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Device[] devices = new Device[10];
        Device smartphone = new SmartPhone();
        Device laptop = new Laptop();
        Device television = new Television();
        boolean isExist;
        do {
            System.out.println("------ MENU DEVICES MANAGEMENT ------");
            System.out.println("1. SmartPhone");
            System.out.println("2. Television");
            System.out.println("3. Laptop");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    do {
                         isExist = false;
                        System.out.println("------ MENU DEVICES MANAGEMENT ------");
                        System.out.println("1. Sạc");
                        System.out.println("2. kết nối wifi");
                        System.out.println("3. Tắt");
                        System.out.println("4. Bật");
                        System.out.println("5. Thoát");
                        int choiceAction = Integer.parseInt(sc.nextLine());
                        switch (choiceAction) {
                            case 1:
                                ((SmartPhone) smartphone).charge();
                                break;
                            case 2:
                                ((SmartPhone) smartphone).connectWifi();
                                break;
                            case 3:
                                smartphone.turnOff();
                                break;
                            case 4:
                                 smartphone.turnOn();
                                break;
                            case 5:
                                isExist = true;
                                System.out.println("Đang thoát...");
                                break;
                        }
                    } while (!isExist);
                    break;
                case 2:
                    do {
                        isExist = false;
                        System.out.println("------ MENU DEVICES MANAGEMENT ------");
                        System.out.println("1. Sạc");
                        System.out.println("2. kết nối wifi");
                        System.out.println("3. Tắt");
                        System.out.println("4. Bật");
                        System.out.println("5. Thoát");
                        int choiceAction = Integer.parseInt(sc.nextLine());
                        switch (choiceAction) {
                            case 1:
                                System.out.println("Không thể sạc!");
                                break;
                            case 2:
                                ((Television) television).connectWifi();
                                break;
                            case 3:
                                television.turnOff();
                                break;
                            case 4:
                                television.turnOn();
                                break;
                            case 5:
                                isExist = true;
                                System.out.println("Đang thoát...");
                                break;
                        }
                    } while (!isExist);
                    break;
                case 3:
                    do {
                        isExist = false;
                        System.out.println("------ MENU DEVICES MANAGEMENT ------");
                        System.out.println("1. Sạc");
                        System.out.println("2. kết nối wifi");
                        System.out.println("3. Tắt");
                        System.out.println("4. Bật");
                        System.out.println("5. Thoát");
                        int choiceAction = Integer.parseInt(sc.nextLine());
                        switch (choiceAction) {
                            case 1:
                                ((Laptop) laptop).charge();
                                break;
                            case 2:
                                ((Laptop) laptop).connectWifi();
                                break;
                            case 3:
                                laptop.turnOff();
                                break;
                            case 4:
                                laptop.turnOn();
                                break;
                            case 5:
                                isExist = true;
                                System.out.println("Đang thoát...");
                                break;
                        }
                    } while (!isExist);
                    break;
                case 4:
                    System.out.println("Đang thoát chương trình...");
                    System.exit(0);
                    break;
                    default:
                        System.out.println("Vui lòng nhập đúng lựa chọn! ");
            }
        } while (true);
    }


}
