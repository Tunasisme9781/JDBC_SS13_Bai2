public class main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[10];
        shapes[0] = new Circle("Hình tròn với bán kính = 5",5);
        shapes[1] = new Circle("Hình tròn với bán kính = 3",3);
        shapes[2] = new Rectangle("Hình chữ nhật",3,5);
        for (int i = 0; i<10;i++){
            System.out.println("");
            if(shapes[i] != null){
                shapes[i].displayInfo();
                if(shapes[i] instanceof Drawable){
                    ((Drawable) shapes[i]).draw();
                }
            }
        }
    }
}
