package inheritance;
// child class extending parent class
public class dog extends animal{
    public String name;
    public int age;

    dog(){
        this.age = 0;
        this.name = " ";
    }

    dog(int noOfLegs, String sound, String type, String name, int age){
        super(noOfLegs, sound, type);
        this.name = name;
        this.age = age;
    }

    public void handShake(){
        System.out.println(name + "is doing handshake");
    }
}
