package inheritance;
// main to create object of child class
public class Main {
    public static void main(String[] args) {
        dog Tom = new dog(4, "bark", "mammal", "tom", 10);
        Tom.handShake();
        Tom.sleep();
    }
}
