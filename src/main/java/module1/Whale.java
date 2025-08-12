package module1;

public class Whale extends TheMammal {

    @Override
    void print() {
        System.out.print("Кит, ");
        super.print();
    }
}