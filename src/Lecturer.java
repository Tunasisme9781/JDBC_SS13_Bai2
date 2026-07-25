import java.util.Scanner;

public class Lecturer extends Staff implements ICapability {
    private int teachingHours;


    @Override
    public void checkPerformance() {
        if (this.teachingHours >= 48) {
            System.out.printf("Lecturer %s đạt đủ KPI", this.getName());
        } else {
            System.out.printf("Lecturer %s không đạt đủ KPI", this.getName());
        }
    }

    @Override
    public double calculateTotalSalary() {
        return this.getBaseSalary() + (teachingHours * 200.000);
    }

    public Lecturer() {
    }

    public Lecturer(String name, String id, double baseSalary, int teachingHours) {
        super(name, id, baseSalary);
        this.teachingHours = teachingHours;
    }

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    public void inputData(Scanner sc, Staff[] staff, int index) {
        //Nhập ID
        boolean isExit;
        do {
            System.out.print("Nhập ID: ");
            isExit = true;
            String idLecturer = sc.nextLine();
            if (idLecturer == null || idLecturer.trim().isEmpty()) {
                System.out.println("ID không được để trống! Nhập lại.");
                isExit = false;
            }
            for (int i = 0; i < index; i++) {
                if (staff[i].getId().equals(idLecturer)) {
                    System.out.println("ID đã tồn tại! Nhập lại.");
                    isExit = false;
                }
            }
            if (isExit) {
                this.setId(idLecturer);
            }
        } while (!isExit);
        //Nhập tên
        do {
            isExit = true;
            System.out.print("Nhập tên: ");
            String nameLecturer = sc.nextLine();
            if (nameLecturer == null || nameLecturer.trim().isEmpty()) {
                System.out.println("Tên không được để trống! Nhập lại.");
                isExit = false;
            }
            if (isExit) {
                this.setName(nameLecturer);
            }
        } while (!isExit);

        //Nhập lương cơ bản
        do {
            isExit = true;
            try {
                System.out.print("Nhập lương cơ bản: ");
                double salaryLecturer = Double.parseDouble(sc.nextLine());
                if (salaryLecturer < 0) {
                    System.out.println("Lương không được nhỏ hơn 0! Nhập lại.");
                    isExit = false;
                } else {
                    this.setBaseSalary(salaryLecturer);
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng định dạng!");
                isExit = false;
            }
        } while (!isExit);

        //Nhập giờ làm việc
        do {
            isExit = true;
            try {
                System.out.print("Nhập giờ làm việc: ");
                int hourLecturer = Integer.parseInt(sc.nextLine());
                if (hourLecturer < 0) {
                    System.out.println("Giờ làm không được nhỏ hơn 0! Nhập lại.");
                    isExit = false;
                } else {
                    this.teachingHours = hourLecturer;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng với giờ là số nguyên");
                isExit = false;
            }
        } while (!isExit);


    }

    public void displayData(Scanner sc, Staff[] staff, int index) {


        System.out.printf("%d. ID: %s  -  Tên: %s  -  Giờ làm: %d  -  Lương: %.2f", index + 1, this.getId(), this.getName(), this.getTeachingHours(), this.calculateTotalSalary());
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
                    System.out.println("3. Sửa giờ làm việc");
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
                            //Nhập giờ làm việc
                            do {
                                isExitUpdate = true;
                                try {
                                    System.out.print("Nhập giờ làm việc: ");
                                    int hourLecturer = Integer.parseInt(sc.nextLine());
                                    if (hourLecturer < 0) {
                                        System.out.println("Giờ làm không được nhỏ hơn 0! Nhập lại.");
                                        isExitUpdate = false;
                                    } else {
                                        ((Lecturer) staff[pos]).setTeachingHours(hourLecturer);
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Vui lòng nhập đúng với giờ là số nguyên");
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
