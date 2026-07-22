public abstract class Shape {
    private String name;
    public Shape(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public Shape() {
    }

    public void setName(String name) {
        this.name = name;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    public  void displayInfo(){
        System.out.println("Shape Name: " + this.name);
        System.out.printf("Shape Area: %.2f\n" , this.getArea());
        System.out.printf("Shape Perimeter: %.2f\n" , this.getPerimeter());
    };
}
