package inheritance;
// parent class
public class animal {
    public int noOfLegs;
    public String sound;
    public String type;

    public void sleep() {
        System.out.println("sleeping");
    }

    public void eat() {
        System.out.println("eating");
    }

    animal() {
        this.noOfLegs = -1;
        this.sound = "";
        this.type = "";
    }

    public animal(int noOfLegs, String sound, String type) {
        this.noOfLegs = noOfLegs;
        this.sound = sound;
        this.type = type;
    }
}
