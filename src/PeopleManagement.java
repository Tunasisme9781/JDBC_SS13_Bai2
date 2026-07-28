import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class PeopleManagement {
    public static void main(String[] args) {
        List<People> peopleList = new LinkedList<>();
        People people = new People();
        boolean isExit = true;
        int choice;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("****************** MENU QUẢN LÝ NGƯỜI DÙNG ******************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            while (true) {
                try {
                    System.out.print("Lựa chọn của bạn: ");

                    choice = Integer.parseInt(sc.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Vui lòng nhập một số!");
                }
            }
            switch (choice) {
                case 1:
                    People peopleInput = new People();
                    peopleInput.inputData(sc,peopleInput,peopleList);
                    peopleList.add(peopleInput);
                    break;
                case 2:
                    deletePeople(sc,people,peopleList);
                    break;
                case 3:
                    System.out.println("Danh sách người dùng");
                    for(People p : peopleList){
                        p.displayData();
                    }
                    break;
                case 4:
                    System.out.println("Đang thoát...");
                    System.exit(0);
                    break;
                    default:
                        System.out.println("Vui lòng nhập đúng lựa chọn!");

            }
        } while (true);
    }
    public static void deletePeople(Scanner sc,People people,List<People> peopleList){
        boolean isExit;
        int valid =-1;
        do { isExit = true;
            System.out.print("Nhập Email người dùng: ");
            String emailUser = sc.nextLine();
            if(emailUser.trim().isEmpty() || emailUser == null){
                System.out.println("Vui lòng không để trống!");
                isExit = false;
                continue;
            }
            for(int i = 0; i < peopleList.size(); i++){
                if(peopleList.get(i).getEmail().equals(emailUser)){
                    peopleList.remove(i);
                    System.out.println("Xóa thành công người dùng!");
                    valid = i;
                    break;
                }
            }
            if(valid==-1){
                System.out.println("Email không tồn tại!");
                isExit = false;
            }

        }while (!isExit);
    }
}
