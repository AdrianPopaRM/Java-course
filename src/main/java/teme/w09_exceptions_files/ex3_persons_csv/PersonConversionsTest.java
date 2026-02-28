package teme.w09_exceptions_files.ex3_persons_csv;

/**
 * Manual tests just for the Person class, for the 2 conversion methods (to/from CSV line)
 */
public class PersonConversionsTest {
    public static void main(String[] args) {

        // convert a valid line to a Person object:
        String line = "Andrei,187121200099,07455555,182";

        Person p = Person.convertFromLine(line);
        System.out.println("Reconstructed person: " + p);

        // now convert the person back to a CSV line:
        String p1AsLine = p.convertToLine();
        System.out.println("Converted back to line: " + p1AsLine);


        // test it also for an invalid line, what person do we get
        Person p2 = Person.convertFromLine("Ion,2222");
        System.out.println("Person p2: " + p2);
    }
}
