package module1;

public class Cat extends TheMammal {

    @Override
    void print() {
        System.out.print("Кошка, ");
        super.print();
        System.out.printf("и имеет %s.", wook);
    }
}