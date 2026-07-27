import java.util.ArrayList;
import java.util.Scanner;

public abstract class Drink {
    private String id;
    private String name;
    private double price;

    public Drink() {
    }

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void prepare();

    public void inputData(Scanner sc, ArrayList<Drink> drinks) {
        boolean isExit;
        // Nhập ID
        do {
            System.out.print("Nhập ID: ");
            isExit = true;
            String idDrink = sc.nextLine();
            if (idDrink == null || idDrink.trim().isEmpty()) {
                System.out.println("ID không được để trống! Nhập lại.");
                isExit = false;
            }
            for (int i = 0; i < drinks.size(); i++) {
                if (drinks.get(i).getId().equals(idDrink)) {
                    System.out.println("ID đã tồn tại! Nhập lại.");
                    isExit = false;
                }
            }
            if (isExit) {
                this.setId(idDrink);
            }
        } while (!isExit);

        // Nhập tên
        do {
            isExit = true;
            System.out.print("Nhập tên món: ");
            String nameDrink = sc.nextLine();
            if (nameDrink == null || nameDrink.trim().isEmpty()) {
                System.out.println("Tên không được để trống! Nhập lại.");
                isExit = false;
            }
            if (isExit) {
                this.setName(nameDrink);
            }
        } while (!isExit);

        // Nhập giá
        do {
            isExit = true;
            try {
                System.out.print("Nhập giá: ");
                double priceDrink = Double.parseDouble(sc.nextLine());
                if (priceDrink < 0) {
                    System.out.println("Giá không được nhỏ hơn 0! Nhập lại.");
                    isExit = false;
                } else {
                    this.setPrice(priceDrink);
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng định dạng!");
                isExit = false;
            }
        } while (!isExit);
    }

    public void displayData(int index) {
        System.out.printf("%d. ID: %s  -  Tên: %s  -  Giá: %.2f  -  Cách pha: ",
                index + 1, this.getId(), this.getName(), this.getPrice());
        this.prepare();
    }
}
