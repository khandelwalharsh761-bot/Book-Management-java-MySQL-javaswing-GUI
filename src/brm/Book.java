package brm;

public class Book {
    private int bookId;
    private String title,publisher,author;
    private double price;
    public void setBookId(int bookId){
        this.bookId=bookId;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setPublisher(String publisher){
        this.publisher=publisher;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public int getBookId(){
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

}
