public class Main {
    public static void main(String[] args) {
        Animal dog2 = new RobotDog("Bolt", 2, 90);
        dog2.makeSound();
        dog2.eat();

        Animal a = new RobotDog("Bolt", 2, 90);
        a.eat();
        a.makeSound();

        RobotDog r1 = new RobotDog("Bolt", 2, 80);
       r1.eat();
       r1.makeSound();
       r1.recharge();
    }
}
