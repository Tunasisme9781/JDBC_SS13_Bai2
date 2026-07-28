import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AttendanceManager implements Manage<Student> {
    private final Scanner sc = new Scanner(System.in);
    private final List<Student> students = new ArrayList<>();

    @Override
    public void add(Student item) {
        item.inputData(sc, students);
        students.add(item);
        System.out.println("Thêm sinh viên thành công!");
    }

    @Override
    public void delete(int index) {
        if(students.size() <= 0) {
            System.out.println("Danh sách trống!");
        }
        else{
            Student student = findStudentById();
            if (student != null) {
                students.remove(student);
                System.out.println("Xóa sinh viên thành công!");
            }
        }


    }

    @Override
    public void update(int index, Student item) {
        if(students.size() <= 0) {
            System.out.println("Danh sách trống!");
        }
        else {
            Student student = findStudentById();
            if (student != null) {
                student.inputData(sc);
                System.out.println("Cập nhật sinh viên thành công!");
            }
        }


    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống!");
            return;
        }
        System.out.println("========== DANH SÁCH SINH VIÊN ==========");
        for (Student student : students) {
            student.displayData();
        }
    }

    private Student findStudentById() {
        boolean isExist;
        do {
            isExist = true;
            System.out.print("Nhập id: ");
            String idStud = sc.nextLine();
            if (idStud.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isExist = false;
                continue;
            }
            for (Student s : students) {
                if (s.getId().equals(idStud)) {
                    return s;
                }
            }
            System.out.println("Id không tồn tại! Nhập lại.");
            isExist = false;
        } while (!isExist);
        return null;
    }

    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        boolean running = true;

        do {
            System.out.println("************** MENU QUẢN LÝ ĐIỂM DANH **************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(manager.sc.nextLine());
                switch (choice) {
                    case 1:
                        manager.add(new Student());
                        break;
                    case 2:
                        manager.update(0, null);
                        break;
                    case 3:
                        manager.delete(0);
                        break;
                    case 4:
                        manager.display();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Tạm biệt!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
            }
        } while (running);
    }
}
