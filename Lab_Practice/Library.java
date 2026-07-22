public class Library {
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int available;

    //constructor
    public Library(){
        isbn = "0000";
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
        available = 0;
    }

    public Library(String isbn, String title, String author, double price, int avaiable){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.available = avaiable;
    }

    public String getisbn(){ return isbn;}
    public String getTitle(){ return title;}
    public String getAuthor(){ return author;}
    public double getPrice(){ return price;}
    public int getCopies(){ return available;}
    

    public void borrow(){
        available--;
        if (available<1) {
            System.out.println("No book available.");
            available = 0;
        }
    }

    public void returnBook(){
        available++;
    }

    public void updatePrice(double newPrice){
        price = newPrice;
    }

    public String getDetail(){
        return "isbn: "+isbn+", title: "+title+", author: "+author+", price: "+price+", available: "+available;
    }

    @Override
    public String toString(){
        return getClass().getSimpleName() +": Book: "+ title+", Available Copies: "+available;
    }
}
