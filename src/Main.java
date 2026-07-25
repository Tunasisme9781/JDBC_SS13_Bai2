import java.util.Scanner;

public class Main {
    public static boolean isExit;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Staff[] staff = new Staff[10];
        Staff staffs;
        Staff staffAdmin = new AdminStaff();
        Staff staffLecturer = new Lecturer();
        int choice;
        int staffIndex = 0;


        while (true) {
            System.out.println("----------- MENU STAFF MANAGEMENT -----------");
            System.out.println("1. Thêm mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    do {
                        isExit = false;
                        System.out.println("-------- LỰA CHỌN ĐỐI TƯỢNG THÊM MỚI -------");
                        System.out.println("1. Giảng viên");
                        System.out.println("2, Nhân viên");
                        System.out.println("3. Thoát");
                        System.out.print("Lựa chọn của bạn: ");
                        choice = Integer.parseInt(sc.nextLine());
                        switch (choice) {
                            case 1:
                                staff[staffIndex] = new Lecturer();
                                ((Lecturer) staff[staffIndex]).inputData(sc, staff, staffIndex);
                                staffIndex++;
                                break;
                            case 2:
                                staff[staffIndex] = new AdminStaff();
                                ((AdminStaff) staff[staffIndex]).inputData(sc, staff, staffIndex);
                                staffIndex++;
                                break;
                            case 3:
                                System.out.println("Đang thoát...");
                                isExit = true;
                                break;
                            default:
                                System.out.println("Vui lòng lựa chọn đúng!");
                        }
                    } while (!isExit);

                    break;
                case 2:
                    do {
                        isExit = false;
                        System.out.println("\n------ CHỌN ĐỐI TƯỢNG HIỂN THỊ DANH SÁCH ------");
                        System.out.println("1. Giảng viên");
                        System.out.println("2, Nhân viên");
                        System.out.println("3. Thoát");
                        System.out.print("Lựa chọn của bạn: ");
                        choice = Integer.parseInt(sc.nextLine());
                        switch (choice) {
                            case 1:
                                System.out.println("------ DANH SÁCH GIẢNG VIÊN ------");
                                for(int i = 0; i<staffIndex; i++){
                                    if(staff[i] instanceof Lecturer){
                                        ((Lecturer) staff[i]).displayData(sc, staff, i);
                                    }

                                }
                                break;
                            case 2:
                                System.out.println("------ DANH SÁCH NHÂN VIÊN ------");
                                for(int i = 0; i<staffIndex; i++){
                                    if(staff[i] instanceof AdminStaff){
                                        ((AdminStaff) staff[i]).displayData(sc, staff, i);
                                    }

                                }
                                break;
                            case 3:
                                System.out.println("Đang thoát...");
                                isExit = true;
                                break;
                            default:
                                System.out.println("Vui lòng lựa chọn đúng!");
                        }
                    } while (!isExit);

                    break;
                case 3:
                    do {
                        isExit = true;
                        System.out.println("\n------ CHỌN ĐỐI TƯỢNG CẬP NHẬT ------");
                        System.out.println("1. Giảng viên");
                        System.out.println("2, Nhân viên");
                        System.out.println("3. Thoát");
                        System.out.println("(* Lưu ý không thể cập nhật ID!)");
                        System.out.print("Lựa chọn của bạn: ");
                        choice = Integer.parseInt(sc.nextLine());
                        switch (choice) {
                            case 1:
                                isExit = false;
                                ((Lecturer) staffLecturer).upDate(sc, staff, staffIndex);
                                break;
                            case 2:
                                isExit = false;
                                ((AdminStaff) staffAdmin).upDate(sc, staff, staffIndex);
                                break;
                            case 3:
                                System.out.println("Đang thoát...");
                                break;
                            default:
                                System.out.println("Vui lòng lựa chọn đúng!");
                        }
                    } while (!isExit);
                    break;
                case 4:
                    do {
                        boolean isValid = false;
                        System.out.print("Nhập ID cần xóa: ");
                        isExit = true;
                        String idAdmin = sc.nextLine();
                        if (idAdmin == null || idAdmin.trim().isEmpty()) {
                            System.out.println("ID không được để trống! Nhập lại.");
                            isExit = false;
                        }
                        for (int i = 0; i < staffIndex; i++) {
                            if (staff[i].getId().equals(idAdmin)) {
                                isValid = true;
                            }
                        }
                        if (!isValid) {
                            System.out.println("ID không tồn tại! Nhập lại.");
                            isExit = false;
                        } else {
                            for (int i = 0; i < staffIndex; i++) {
                                staff[i] = staff[i+1];
                            }
                            staffIndex--;
                        }

                    }while (!isExit);
                    break;
                case 5:
                    break;
            }
        }
    }


}
