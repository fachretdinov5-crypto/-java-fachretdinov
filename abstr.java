public abstract class abstr  {
    protected String name;
    protected String genre;
    protected String author;

    public abstr(String name, String genre, String author) {
        this.name = name;
        this.genre = genre;
        this.author = author;
    }

    public void showname(){
        System.out.println("Название: "+name);
    }
    
    public void showgenre(){
        System.out.println("Жанр: "+genre);
    }
    public void showauthor(){
        System.out.println("Автор: "+author);
    }
    
}

