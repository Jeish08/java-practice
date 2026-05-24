public class Duck extends Animal implements Flyable, Swimmable {
    public Duck(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println(getName()+" is eating bread");
    }
    @Override
    public void fly() {
        System.out.println(getName() + " is flying low!");
    }
    @Override
    public void swim() {
        System.out.println(getName() + " is swimming!");
    }
}
