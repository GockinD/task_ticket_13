import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<String> books = new ArrayList<>(List.of(
                "Война и мир", "Преступление и наказание", "Мастер и Маргарита",
                "Евгений Онегин", "Отцы и дети", "Герой нашего времени",
                "Мертвые души", "Анна Каренина", "Идиот", "Братья Карамазовы",
                "Тихий Дон", "Доктор Живаго", "Собачье сердце", "Обломов"
        ));
        System.out.println(distributedBooks(books));
    }

    public static List<String> distributedBooks(List<String> books) {
        final int SHELVES_COUNT = 5;

        Collections.sort(books);

        List<String> result = new ArrayList<>();
        int totalBooks = books.size();

        for (int i = 0; i < SHELVES_COUNT; i++) {
            int start = i * totalBooks / SHELVES_COUNT;
            int end = (i + 1) * totalBooks / SHELVES_COUNT;

            List<String> shelf = new ArrayList<>(books.subList(start, end));
            result.add("Полка " + (i + 1) + ": " + shelf + "\n");
        }
        return result;
    }
}
