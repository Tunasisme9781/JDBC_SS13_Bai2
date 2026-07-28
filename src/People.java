import java.util.List;
import java.util.Scanner;

public class People {
    private String name;
    private String email;
    private String phoneNumber;

    public People() {
    }

    public People(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void inputData(Scanner sc, People people, List<People> peopleList) {
        boolean isExit ;
        do {
            isExit = true;
            System.out.print("Nhập tên người dùng: ");
            String nameUser = sc.nextLine();
            if(nameUser.trim().isEmpty() || nameUser == null){
                System.out.println("Vui lòng không để trống!");
                isExit = false;
            }
            else
                this.setName(nameUser);
        }while (!isExit);
        //Nhập email
        do {isExit = true;
            System.out.print("Nhập Email người dùng: ");
            String emailUser = sc.nextLine();
            if(emailUser.trim().isEmpty() || emailUser == null){
                System.out.println("Vui lòng không để trống!");
                isExit = false;
                continue;
            }
            for(People peoples:peopleList){
                if(peoples.getEmail().equals(emailUser)){
                    System.out.println("Email đã tồn tại!");
                    isExit = false;
                }
                continue;
            }
            if(isExit){
                this.setEmail(emailUser);
            }
        }while (!isExit);

        do {isExit = true;
            System.out.print("Nhập số điện thoại người dùng: ");
            String phoneNumberUser = sc.nextLine();
            if(phoneNumberUser.trim().isEmpty() || phoneNumberUser == null){
                System.out.println("Vui lòng không để trống!");
                isExit = false;
                continue;
            }
            if(phoneNumberUser.length() != 10){
                System.out.println("Số điện thoại phải có 10 chữ số!");
                isExit = false;
                continue;
            }
            if(isExit){
                this.setPhoneNumber(phoneNumberUser);
            }
        }while (!isExit);
    }
    public void displayData() {
        System.out.printf("Tên: %s, Email: %s , Phone Number: %s\n", this.name, this.email, this.phoneNumber);
    }
}
