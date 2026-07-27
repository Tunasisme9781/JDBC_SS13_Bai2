import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static boolean isExit;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Drink> drinks = new ArrayList<>();
        int choice;

        while (true) {
            System.out.println("----------- MENU QUÁN CÀ PHÊ -----------");
            System.out.println("1. Thêm món vào Menu");
            System.out.println("2. Hiển thị Menu");
            System.out.println("3. Áp dụng mã giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê giá trung bình");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    do {
                        isExit = false;
                        System.out.println("-------- LỰA CHỌN ĐỒ UỐNG THÊM MỚI -------");
                        System.out.println("1. Cà phê");
                        System.out.println("2. Trà trái cây");
                        System.out.println("3. Thoát");
                        System.out.print("Lựa chọn của bạn: ");
                        choice = Integer.parseInt(sc.nextLine());
                        switch (choice) {
                            case 1:
                                Drink coffee = new Coffee();
                                coffee.inputData(sc, drinks);
                                drinks.add(coffee);
                                System.out.println("Thêm cà phê thành công!");
                                break;
                            case 2:
                                Drink fruitTea = new FruitTea();
                                fruitTea.inputData(sc, drinks);
                                drinks.add(fruitTea);
                                System.out.println("Thêm trà trái cây thành công!");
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
                    if (drinks.isEmpty()) {
                        System.out.println("Menu đang trống!");
                    } else {
                        System.out.println("------ DANH SÁCH ĐỒ UỐNG ------");
                        for (int i = 0; i < drinks.size(); i++) {
                            drinks.get(i).displayData(i);
                        }
                    }
                    break;
                case 3:
                    if (drinks.isEmpty()) {
                        System.out.println("Menu đang trống! Không thể áp dụng giảm giá.");
                    } else {
                        boolean isValidDiscount = false;
                        do {
                            isValidDiscount = true;
                            try {
                                System.out.print("Nhập phần trăm giảm giá: ");
                                double percentage = Double.parseDouble(sc.nextLine());
                                if (percentage < 0 || percentage > 100) {
                                    System.out.println("Phần trăm giảm giá phải từ 0 đến 100! Nhập lại.");
                                    isValidDiscount = false;
                                } else {
                                    for (int i = 0; i < drinks.size(); i++) {
                                        ((IPromotion) drinks.get(i)).applyDiscount(percentage);
                                    }
                                    System.out.println("Áp dụng giảm giá " + percentage + "% thành công!");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập đúng định dạng!");
                                isValidDiscount = false;
                            }
                        } while (!isValidDiscount);
                    }
                    break;
                case 4:
                    if (drinks.isEmpty()) {
                        System.out.println("Menu đang trống! Không thể xóa.");
                    } else {
                        do {
                            boolean isValid = false;
                            System.out.print("Nhập ID cần xóa: ");
                            isExit = true;
                            String idDelete = sc.nextLine();
                            if (idDelete == null || idDelete.trim().isEmpty()) {
                                System.out.println("ID không được để trống! Nhập lại.");
                                isExit = false;
                            } else {
                                for (int i = 0; i < drinks.size(); i++) {
                                    if (drinks.get(i).getId().equals(idDelete)) {
                                        isValid = true;
                                        drinks.remove(i);
                                        System.out.println("Xóa món thành công!");
                                        break;
                                    }
                                }
                                if (!isValid) {
                                    System.out.println("ID không tồn tại! Nhập lại.");
                                    isExit = false;
                                }
                            }
                        } while (!isExit);
                    }
                    break;
                case 5:
                    if (drinks.isEmpty()) {
                        System.out.println("Menu đang trống! Không thể thống kê.");
                    } else {
                        double total = 0;
                        for (int i = 0; i < drinks.size(); i++) {
                            total += drinks.get(i).getPrice();
                        }
                        double average = total / drinks.size();
                        System.out.printf("Giá tiền trung bình của tất cả đồ uống: %.2f%n", average);
                    }
                    break;
                case 6:
                    System.out.println("Đang thoát chương trình...");
                    return;
                default:
                    System.out.println("Vui lòng lựa chọn đúng!");
            }
        }
    }
}
