package Person;

public class Person extends Eatable,Sleepable,Workablee {
    @Override
    public void eat(){
        System.out.println("Person Eating");
    }
    @Override
    public void sleep(){
        System.out.println("Person Sleeping");
    }
    @Override
    public void work(){
        System.out.println("Person Working");
    }
}
