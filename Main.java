
public class Main {
    public static void main (String [] args){
    Dog dog1 = new Dog();
    dog1.name = "Buddy";
    dog1.breed = "Golden Retiever";
    dog1.age = 3;


    Dog dog2 = new Dog();
    dog2.name = "Lucy";
    dog2.breed = "Podle";
    dog2.age = 5;

    System.out.println("Dog 1: Name = " + dog1.name +", Breed = " + dog1.breed +", Age= " + dog1.age);
    System.out.println("Dog 2: Name = " + dog2.name +", Breed = " + dog2.breed +", Age= " + dog2.age);

    }
}