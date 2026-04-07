public class Main {
      public static void main(String[] args) {
        // Создаём объекты наследников
        Song song = new Song("Bohemian Rhapsody", "Rock", 1975, 355, "Queen");
        Book book = new Book("Мастер и Маргарита", "Роман", 1967, 480, "Художественная литература");

        // Используем методы
        song.displayInfo();
        song.play();
        song.showGenre();
        song.showAge();
        
        System.out.println();
        
        book.displayInfo();
        book.read();
        book.showGenre();
        book.showAge();

        // Полиморфизм
        System.out.println("\n--- ПОЛИМОРФИЗМ ---");
        Author[] works = {song, book};
        
        for (Author work : works) {
            work.displayInfo();
            System.out.println("Характеристика (секунды/страницы): " + work.getDuration());
            work.showGenre();
            System.out.println("---");
        }

        // Сравнение по длительности/объёму
        System.out.println("\n--- СРАВНЕНИЕ ---");
        System.out.println("Длительность песни: " + song.getDuration() + " сек");
        System.out.println("Объём книги: " + book.getDuration() + " стр");
        
        if (song.getDuration() < book.getDuration()) {
          

        System.out.println("Песня короче, чем книга (по числовому значению)");
        } else {
            System.out.println("Книга объёмнее, чем песня");
        }
    }
}
