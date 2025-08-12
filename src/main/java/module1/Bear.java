package module1;

public class Bear extends TheMammal {

    @Override
    void print() {
        System.out.print("Медведь, ");
        super.print();
        System.out.printf("и имеет %s.", wook);
    }
}