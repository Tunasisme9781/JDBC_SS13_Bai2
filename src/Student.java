import java.util.List;
import java.util.Scanner;

public class Student {
    private String id;
    private String name;
    private int age;

    public Student() {
    }

    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void inputData(Scanner sc, List<Student> students) {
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
                    System.out.println("Id đã tồn tại! Nhập lại.");
                    isExist = false;
                    break;
                }
            }
            if (isExist) {
                this.id = idStud;
            }
        } while (!isExist);

        inputNameAndAge(sc);
    }

    public void inputData(Scanner sc) {
        inputNameAndAge(sc);
    }

    private void inputNameAndAge(Scanner sc) {
        boolean isExist;
        do {
            isExist = true;
            System.out.print("Nhập tên: ");
            String nameStud = sc.nextLine();
            if (nameStud.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống! Nhập lại.");
                isExist = false;
            } else {
                this.name = nameStud;
            }
        } while (!isExist);

        do {
            isExist = true;
            try {
                System.out.print("Nhập tuổi: ");
                int ageStud = Integer.parseInt(sc.nextLine());
                if (ageStud < 0 || ageStud > 100) {
                    System.out.println("Tuổi không hợp lệ!");
                    isExist = false;
                } else {
                    this.age = ageStud;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng số tuổi!");
                isExist = false;
            }
        } while (!isExist);
    }

    public void displayData() {
        System.out.printf("Id: %s, Tên: %s, Tuổi: %d%n", id, name, age);
    }
}
