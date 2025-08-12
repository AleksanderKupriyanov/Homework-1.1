package module1;

public abstract class TheMammal implements Animal {

    String spine = "позвоночник";
    String wook = "шерсть";

    void print() {
        System.out.printf("%s, является млекопитающим, и имеет %s, ", animal, spine);
    }

    public void livingInTheWater() {
        System.out.println("живёт в воде.");
    }
}