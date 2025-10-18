public class RobotDog extends Animal {
    int batteryLevel;

    public RobotDog(String name, int age, int batteryLevel) {
        super(name, age);
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void makeSound() {
        System.out.println("Beep! Woof! (Robot Dog Sound)");
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println("RobotDog uses electricity instead of food.");
    }

    public void recharge() {
        System.out.println(name + " is recharging...");
    }
}
