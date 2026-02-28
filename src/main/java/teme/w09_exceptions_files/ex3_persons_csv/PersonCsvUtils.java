package teme.w09_exceptions_files.ex3_persons_csv;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class PersonCsvUtils {

    static List<Person> loadFromCsvFile(String fileName) {
        Path filePath = Paths.get(fileName);
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines.map(line -> Person.convertFromLine(line))
                    .filter(p -> p != null)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    static void writeToCsvFile(String fileName, List<Person> persons) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Person p : persons) {
                String personLine = p.convertToLine();
                writer.write(personLine);
                writer.write("\n");
            }
        } catch (IOException e) {
            System.err.println("Failed to write to file: " + e);
        }
    }
}
