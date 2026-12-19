package hw2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class Homework2 {
    public static void main(String[] args) throws IOException {
        String jsonContent = Files.readString(Path.of("students.json"));

        ObjectMapper mapper = new ObjectMapper();
        List<Student> students = mapper.readValue(jsonContent, new TypeReference<>() {});

        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска: " + year),
                        () -> System.out.println("Книга не найдена")
                );
    }
}