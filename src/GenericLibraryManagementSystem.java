import java.util.ArrayList;
import java.util.Scanner;

public class GenericLibraryManagementSystem {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);

        Library<Book<Integer,Double>> library =new Library<>();

        library.addBook(new Book<>(101,"Java Basics","James",450.0,true));
        library.addBook(new Book<>(103,"DSA Mastery","Striver",600.0,true));
        library.addBook(new Book<>(102,"Spring boot","Martin",750.0,true));
        library.addBook(new Book<>(106,"Clean Code","Robert",800.0,true));


        int choice;
        while(true){
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("===== LIBRARY OPTIONS =====");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Book");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Count Books");
            System.out.println("8. Exit");
            System.out.println();

            System.out.print("Press the number According to your requirement : ");
            choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter the Id to add book");
                    int bookId = sc.nextInt();

                    if(library.isDuplicate(bookId)){
                        System.out.println("Book ID already exists");
                        break;
                    }
                    sc.nextLine();

                    System.out.print("Enter the Book name : ");
                    String name =sc.nextLine();

                    System.out.print("Enter the author name : ");
                    String authorName=sc.nextLine();

                    System.out.print("Enter the price : ");
                    double price=sc.nextDouble();

                    boolean status =true;

                    Book<Integer,Double> newBook = new Book<>(bookId,name,authorName,price,status);
                    library.addBook(newBook);

                    break;

                case 2:
                    library.displayBook();
                    break;

                case 3:
                    System.out.print("Enter the BooK ID to search book : ");
                    int searchId =sc.nextInt();
                    library.searchBook(searchId);

                    break;

                case 4:
                    System.out.print("Enter the Book ID to remove book : ");
                    int remove =sc.nextInt();
                    library.removeBook(remove);

                    break;

                case 5:
                    System.out.print("Enter the book ID to borrow the Book : ");
                    int borrow=sc.nextInt();
                    library.borrowBook(borrow);

                    break;

                case 6:
                    System.out.print("Enter the Book Id to Return Book : ");
                    int returnBook=sc.nextInt();
                    library.returnBook(returnBook);

                    break;

                case 7:
                    library.countBooks();

                    break;

                case 8:
                    System.out.println("Exiting the Library.");
                    sc.close();

                    return;

                default:
                    System.out.println("Invalid choice! Try again...");

            }

        }


    }

}


class Book<T,U>{
    private T bookId;
    private String title;
    private String author;
    private U price;
    private boolean isAvailable;

    public Book(T bookId,String title,String author,U price,boolean isAvailable){
        this.bookId=bookId;
        this.title=title;
        this.author=author;
        this.price=price;
        this.isAvailable=isAvailable;
    }
    public T getBookId(){
        return bookId;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public U getPrice(){
        return price;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public void setPrice(U price){
        this.price=price;
    }
    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }

    public void displayBook(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + title);
        System.out.println("Author Name: " + author);
        System.out.println("Price: " + price);
        System.out.println("Availability: " + isAvailable);
        System.out.println("---------------------------");
    }

}
class Library<T>{
    ArrayList<T> books = new ArrayList<>();

    public void addBook(T book){
        books.add(book);
        System.out.println("Book added successfully");

    }
    public void displayBook(){
        if(books.isEmpty()){
            System.out.println("Library is Empty");
            return;
        }
        for (T bk:books){
            ((Book<?,?>)bk).displayBook();

        }
    }
    public void searchBook(int id) {
        if (books.isEmpty()) {
            System.out.println("Library is Empty");
            return;
        }
            for (T item : books) {
                Book<?, ?> bk = (Book<?, ?>) item;

                if (bk.getBookId().equals(id)) {
                    System.out.println("Book found");
                    bk.displayBook();
                    return;
                }
            }
            System.out.println("Book not found");
        }
    public void removeBook(int id){
        for(int i=0;i<books.size();i++){
            Book<?,?>bk =(Book<?,?>)books.get(i);
            if (bk.getBookId().equals(id)){
                books.remove(i);
                System.out.println("Book removed successfully");
                return;
            }
        }
        System.out.println("Book not found");

    }
    public boolean isAvailable(int id) {
        for (T item : books) {
            Book<?, ?> bk = (Book<?, ?>) item;

            if (bk.getBookId().equals(id)) {
                return bk.getIsAvailable();
            }
        }
        return false;
    }
    public void borrowBook(int id){
        for (T item : books){
            Book<?,?>bk=(Book<?, ?>) item;
            if (bk.getBookId().equals(id)){
                if (bk.getIsAvailable()){
                    bk.setIsAvailable(false);

                    System.out.println("Book borrowed successfully");
                }
                else {
                    System.out.println("Book is already borrowed");
                }
                return;

            }
        }
        System.out.println("Book not found");
    }
    public void returnBook(int id){
        for (int i =0;i<books.size();i++) {
            Book<?, ?> bk = (Book<?, ?>) books.get(i);
            if (bk.getBookId().equals(id)) {
                if (!bk.getIsAvailable()) {
                    bk.setIsAvailable(true);
                    System.out.println("Book returned successfully");
                }
                else {
                    System.out.println("Book is already available");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }
    public boolean isDuplicate(int id) {
        for (T item : books) {
            Book<?, ?> bk = (Book<?, ?>)  item;
            if (bk.getBookId().equals(id)) {
                return true;
            }
        }
        return false;
    }
    public void countBooks() {
    System.out.println("Total books: " + books.size());
    }
}
