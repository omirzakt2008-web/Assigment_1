package Cinema;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Movie defaultMovie = new Movie();
        Movie dune = new Movie("Dune: Part Two", 166, 8.7, true);
        Hall hall1 = new Hall();
        Hall hall2 = new Hall("IMAX Hall", 120, 45, true);
        System.out.println("=== Исходные объекты ===");
        System.out.println(defaultMovie.getInfo());
        System.out.println(dune.getInfo());
        System.out.println(hall1.getInfo());
        System.out.println(hall2.getInfo());
        System.out.println("\n=== Изменение Movie через setter ===");
        System.out.println("До: " + defaultMovie.getInfo());
        defaultMovie.setTitle("Interstellar");
        defaultMovie.setDurationMinutes(169);
        defaultMovie.setRating(8.6);
        defaultMovie.setAgeRestricted(false);
        System.out.println("После: " + defaultMovie.getInfo());
        System.out.println("\n=== Ввод нового билета ===");
        System.out.print("Название фильма: ");
        String inputTitle = scanner.nextLine();
        System.out.print("Номер места: ");
        int inputSeat = scanner.nextInt();
        System.out.print("Цена: ");
        double inputPrice = scanner.nextDouble();
        Ticket userTicket = new Ticket(inputTitle, inputSeat, inputPrice, false);
        System.out.println("Введённый билет: " + userTicket.getInfo());
        System.out.println("\n=== Проверка методов ===");
        System.out.println(dune.getTitle() + " — долгий фильм? " + dune.isLongMovie());
        dune.applyRatingBoost(0.5);
        System.out.println("Новый рейтинг: " + dune.getRating());
        System.out.println(hall2.getHallName() + " — свободных мест: " + hall2.getAvailableSeats());
        boolean booked = hall2.bookSeats(10);
        System.out.println("Забронировано 10 мест? " + booked + ", осталось: " + hall2.getAvailableSeats());
        System.out.println("Цена со скидкой 20%: " + userTicket.calculateDiscountedPrice(20.0));
        userTicket.markAsPaid();
        System.out.println("После оплаты: " + userTicket.getInfo());
        Ticket[] tickets = {
                new Ticket("Interstellar", 12, 2500.0, true),
                new Ticket("Dune: Part Two", 15, 3000.0, false),
                userTicket
        };
        System.out.println("\n=== Массив билетов ===");
        for (int i = 0; i < tickets.length; i++) {
            Ticket t = tickets[i];
            if (!t.isPaid()) {
                t.markAsPaid();
            }
            System.out.println((i + 1) + ". " + t.getInfo() + " | Скидка 10%: " + t.calculateDiscountedPrice(10.0));
        }
        System.out.println("\nВсего создано залов: " + Hall.getTotalHallsCreated());

        scanner.close();
    }
}