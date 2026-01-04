public abstract class Person implements Payable, Comparable<Person> {

    protected int id;
    protected String name;
    protected String surname;

    private static int nextId = 1;

    public Person() {
        id = nextId++;
    }

    public Person(String name, String surname) {
        id = nextId++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public abstract String getPosition();

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    @Override
    public int compareTo(Person p) {
        if (this.getPaymentAmount() > p.getPaymentAmount()) {
            return 1;
        } else if (this.getPaymentAmount() < p.getPaymentAmount()) {
            return -1;
        }
        return 0;
    }
}