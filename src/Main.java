import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<Person> persons = new ArrayList<Person>();

        Person p1 = new Employee("John", "Lennon", "Manager", 27045.78);
        Person p2 = new Student("Ringo", "Starr", 2.3);
        Person p3 = new Employee("George", "Harrison", "Engineer", 50000.00);
        Person p4 = new Student("Paul", "McCartney", 3.2);

        persons.add(p1);
        persons.add(p2);
        persons.add(p3);
        persons.add(p4);

        Collections.sort(persons);

        printData(persons);
    }

    public static void printData(Iterable<Person> list) {
        for (Person person : list) {
            System.out.println(
                    person.toString() + " earns " +
                            String.format("%.2f", person.getPaymentAmount()) +
                            " tenge"
            );
        }
    }
}