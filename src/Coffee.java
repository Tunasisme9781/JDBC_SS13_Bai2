public class Coffee extends Drink implements IPromotion {

    public Coffee() {
    }

    public Coffee(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }

    @Override
    public void applyDiscount(double percentage) {
        this.setPrice(this.getPrice() * (1 - percentage / 100));
    }
}
