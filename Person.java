// ABSTRACT CLASS: common data/behaviour for Doctor and Patient.
// You cannot do "new Person(...)" - only its subclasses can be created.
public abstract class Person {
    private int id;
    private String name;
    private int age;

    public Person(int id, String name, int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    // abstract method: every subclass MUST give its own body
    public abstract String getRole();

    // normal method: shared by all subclasses (they may override it)
    public void displayInfo() {
        System.out.println("[" + getRole() + "] ID: " + id + " | Name: " + name + " | Age: " + age);
    }
}
