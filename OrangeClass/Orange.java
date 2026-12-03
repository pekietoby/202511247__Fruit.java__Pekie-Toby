public class Orange extends Fruit {

    private String orangeColor;

    public Orange(String fruitName, String fruitTaste, String orangeColor) {
        super(fruitName, fruitTaste);
        this.orangeColor = orangeColor;
    }

    public String getorangeColor() {
        return this.orangeColor;
    }

    public void setorangeColor(String orangeColor) {
        this.orangeColor = orangeColor;
    }
}