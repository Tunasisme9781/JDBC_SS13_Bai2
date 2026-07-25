import java.util.Scanner;

public class AdminStaff extends Staff implements ICapability{
    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public AdminStaff(String name, String id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }

    public AdminStaff() {
    }
    @Override
    public double calculateTotalSalary() {
        return super.getBaseSalary()+bonus;
    }

    @Override
    public void checkPerformance() {
        if(calculateTotalSalary() >= 10000000){
            System.out.printf("Nhân viên %s đạt hiệu suất làm việc tốt", super.getName());
        }
        else{
            System.out.printf("Nhân viên %s đạt hiệu suất làm việc không tốt", super.getName());

        }
    }
    public void inputData(Scanner sc, Staff[] staff, int index) {
        //Nhập ID
        boolean isExit;
        do {
            System.out.print("Nhập ID: ");
            isExit = true;
            String idAdmin = sc.nextLine();
            if (idAdmin == null || idAdmin.trim().isEmpty()) {
                System.out.println("ID không được để trống! Nhập lại.");
                isExit = false;
            }
            for (int i = 0; i < index; i++) {
                if (staff[i].getId().equals(idAdmin)) {
                    System.out.println("ID đã tồn tại! Nhập lại.");
                    isExit = false;
                }
            }
            if (isExit) {
                super.setId(idAdmin);
            }
        } while (!isExit);
        //Nhập tên
        do {
            isExit = true;
            System.out.print("Nhập tên: ");
            String nameAdmin = sc.nextLine();
            if (nameAdmin == null || nameAdmin.trim().isEmpty()) {
                System.out.println("Tên không được để trống! Nhập lại.");
                isExit = false;
            }
            if (isExit) {
                super.setName(nameAdmin);
            }
        } while (!isExit);

        //Nhập lương cơ bản
        do {
            isExit = true;
            try {
                System.out.print("Nhập lương cơ bản: ");
                double salaryAdmin = Double.parseDouble(sc.nextLine());
                if(salaryAdmin < 0){
                    System.out.println("Lương không được nhỏ hơn 0! Nhập lại.");
                    isExit = false;
                }else {
                    this.setBaseSalary(salaryAdmin);
                }
            }catch (NumberFormatException e){
                System.out.println("Vui lòng nhập đúng định dạng!");
                isExit = false;
            }
        }while (!isExit);

        //Nhập thưởng
        do {
            isExit = true;
            try {
                System.out.print("Nhập bonus: ");
                double bonusAdmin = Double.parseDouble(sc.nextLine());
                if(bonusAdmin < 0){
                    System.out.println("Bonus không được nhỏ hơn 0! Nhập lại.");
                    isExit = false;
                }else {
                    this.bonus = bonusAdmin;
                }
            }catch (NumberFormatException e){
                System.out.println("Vui lòng nhập đúng định dạng!");
                isExit = false;
            }
        }while (!isExit);


    }
    public void displayData(Scanner sc,Staff[] staff,int index){
        System.out.printf("%d. ID: %s  -  Tên: %s  -  Bonus: %.2f  -  Lương: %.2f",index+1,this.getId(),this.getName(),this.bonus,this.calculateTotalSalary());
        System.out.println("");
    }

    public void upDate(Scanner sc, Staff[] staff, int index) {
        boolean isExit;
        boolean isExitUpdate = false;
        boolean isUpdate = false;
        int pos = -1;
        do {
            boolean isValid = false;
            System.out.print("Nhập ID cập nhật: ");
            isExit = true;
            String idAdmin = sc.nextLine();
            if (idAdmin == null || idAdmin.trim().isEmpty()) {
                System.out.println("ID không được để trống! Nhập lại.");
                isExit = false;
            }
            for (int i = 0; i < index; i++) {
                if (staff[i].getId().equals(idAdmin)) {
                    isValid = true;
                    pos = i;
                }
            }
            if (!isValid) {
                System.out.println("ID không tồn tại! Nhập lại.");
                isExit = false;
            }
            if (isValid && pos != -1) {
                do {
                    isUpdate = true;
                    System.out.println("------ CHỌN CHỨC NĂNG CẦN SỬA ------");
                    System.out.println("1. Sửa tên");
                    System.out.println("2. Sửa lương cơ bản");
                    System.out.println("3. Sửa thưởng");
                    System.out.println("4. Thoát");
                    System.out.print("Lựa chọn của bạn: ");
                    int choice = Integer.parseInt(sc.nextLine());
                    switch (choice) {
                        case 1:
                            isExit = false;
                            isUpdate = false;
                            do {
                                isExitUpdate = true;
                                System.out.print("Nhập tên: ");
                                String nameLecturer = sc.nextLine();
                                if (nameLecturer == null || nameLecturer.trim().isEmpty()) {
                                    System.out.println("Tên không được để trống! Nhập lại.");
                                    isExitUpdate = false;
                                }
                                if (isExitUpdate) {
                                    staff[pos].setName(nameLecturer);
                                }
                            } while (!isExitUpdate);
                            break;
                        case 2:
                            isExit = false;
                            isUpdate = false;
                            //Nhập lương cơ bản
                            do {isExitUpdate = true;
                                try {
                                    System.out.print("Nhập lương cơ bản: ");
                                    double salaryLecturer = Double.parseDouble(sc.nextLine());
                                    if (salaryLecturer < 0) {
                                        System.out.println("Lương không được nhỏ hơn 0! Nhập lại.");
                                        isExitUpdate = false;
                                    } else {
                                        staff[pos].setBaseSalary(salaryLecturer);
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Vui lòng nhập đúng định dạng!");
                                    isExitUpdate = false;
                                }
                            } while (!isExitUpdate);
                            break;
                        case 3:
                            isUpdate = false;
                            isExit = false;
                            do {
                                isExitUpdate = true;
                                try {
                                    System.out.print("Nhập thưởng bonus: ");
                                    double bonusLecturer = Double.parseDouble(sc.nextLine());
                                    if (bonusLecturer < 0) {
                                        System.out.println("Thưởng không được nhỏ hơn 0! Nhập lại.");
                                        isExitUpdate = false;
                                    } else {
                                        ((AdminStaff) staff[pos]).setBonus(bonusLecturer);
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Vui lòng nhập đúng với bonus là số nguyên");
                                    isExitUpdate = false;
                                }
                            } while (!isExitUpdate);
                            break;
                        case 4:
                            System.out.println("Đang thoát...");
                            isExit = true;
                            break;
                        default:
                            System.out.println("Vui lòng nhập đúng lựa chọn!");
                    }
                }while (!isUpdate);
            }
        } while (!isExit);
    }
}
