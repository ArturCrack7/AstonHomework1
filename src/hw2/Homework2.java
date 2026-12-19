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
        // 1. Читаем файл с помощью Java NIO
        String jsonContent = Files.readString(Path.of("students.json"));

        // 2. Парсим JSON в List<Student> с помощью Jackson
        ObjectMapper mapper = new ObjectMapper();
        List<Student> students = mapper.readValue(jsonContent, new TypeReference<>() {});

        // 3. Единый стрим без промежуточных переменных
        students.stream()
                .peek(System.out::println)                         // Вывести каждого студента
                .map(Student::getBooks)                            // Получить список книг для каждого студента
                .flatMap(List::stream)                             // Получить общий поток книг
                .sorted(Comparator.comparingInt(Book::getPages))   // Отсортировать по количеству страниц
                .distinct()                                        // Оставить только уникальные книги
                .filter(book -> book.getYear() > 2000)             // Оставить выпущенные после 2000 года
                .limit(3)                                          // Ограничить стрим 3 элементами
                .map(Book::getYear)                                // Получить годы выпуска
                .findFirst()                                       // Короткое замыкание -> Optional<Integer>
                .ifPresentOrElse(                                  // Вывести год или сообщение об отсутствии
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Такая книга отсутствует")
                );
    }
}