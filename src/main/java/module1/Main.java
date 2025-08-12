package module1;

public class Main {
    public static void main(String[] args) {

        TheMammal cat = new Cat();
        cat.print();
        System.out.println();

        TheMammal bear = new Bear();
        bear.print();
        System.out.println();

        TheMammal whale = new Whale();
        whale.print();
        whale.livingInTheWater();

        Fish fish = new Fish();
        fish.livingInTheWater();
    }
}