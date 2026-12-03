public class Main {

    public static void main(String[] args) {
        Fruit fruit = new Fruit("Orange", "Sweet");
        System.out.println("Fruit: " + fruit.getfruitName());
        System.out.println("Taste: " + fruit.getfruitTaste());

        fruit.setfruitTaste("Sour");
        System.out.println("Updated Taste: " + fruit.getfruitTaste());

        Orange orange = new Orange("Orange", "Citrusy", "Bright Orange");
        System.out.println("Name: " + orange.getfruitName());
        System.out.println("Taste: " + orange.getfruitTaste());
        System.out.println("Color: " + orange.getorangeColor());
    }
}