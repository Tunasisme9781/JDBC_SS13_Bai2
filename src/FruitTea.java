public class FruitTea extends Drink implements IPromotion {

    public FruitTea() {
    }

    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi");
    }

    @Override
    public void applyDiscount(double percentage) {
        this.setPrice(this.getPrice() * (1 - percentage / 100));
    }
}
