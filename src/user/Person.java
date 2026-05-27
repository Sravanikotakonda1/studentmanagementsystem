package user;

public abstract class Person {

    protected String username;

    public Person(String username) {
        this.username = username;
    }

    abstract void role();
}