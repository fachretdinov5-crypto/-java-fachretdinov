public abstract class Author {
    protected String title;      // Название произведения
    protected String genre;      // Жанр
    protected int year;          // Год создания

    public Author(String title, String genre, int year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
    }

    // Абстрактные методы (должны быть переопределены)
    public abstract void displayInfo();
    public abstract int getDuration(); // Длительность в минутах (для песен) или страницы (для книг)

    // Конкретный метод
    public void showGenre() {
        System.out.println("Жанр: " + genre);
    }

    public void showAge() {
        int currentYear = java.time.Year.now().getValue();
        System.out.println("Возраст произведения: " + (currentYear - year) + " лет");
    }
}

// Наследник 1: Песня
class Song extends Author {
    private int durationSeconds;  // Длительность в секундах
    private String singer;        // Исполнитель

    public Song(String title, String genre, int year, int durationSeconds, String singer) {
        super(title, genre, year);
        this.durationSeconds = durationSeconds;
        this.singer = singer;
    }

   // @id86240433 (@Override)
    public void displayInfo() {
        System.out.println("=== ПЕСНЯ ===");
        System.out.println("Название: " + title);
        System.out.println("Исполнитель: " + singer);
        System.out.println("Жанр: " + genre);
        System.out.println("Год выпуска: " + year);
        System.out.println("Длительность: " + durationSeconds + " сек (" + (durationSeconds / 60) + " мин " + (durationSeconds % 60) + " сек)");
    }

   // @id86240433 (@Override)
    public int getDuration() {
        return durationSeconds;
    }

    public void play() {
        System.out.println("🎵 Сейчас играет: " + title + " - " + singer);
    }
}

// Наследник 2: Книга
class Book extends Author {
    private int pages;           // Количество страниц
    private String publisher;    // Издательство

    public Book(String title, String genre, int year, int pages, String publisher) {
        super(title, genre, year);
        this.pages = pages;
        this.publisher = publisher;
    }

  //  @id86240433 (@Override)
    public void displayInfo() {
        System.out.println("=== КНИГА ===");
        System.out.println("Название: " + title);
        System.out.println("Издательство: " + publisher);
        System.out.println("Жанр: " + genre);
        System.out.println("Год издания: " + year);
        System.out.println("Количество страниц: " + pages);
    }

   // @id86240433 (@Override)
    public int getDuration() {
        return pages;
    }

    public void read() {
        System.out.println("📖 Читаем книгу: " + title);
    }
}