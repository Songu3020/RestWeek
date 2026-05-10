    import java.util.ArrayList;
    import java.util.Random;
    import java.util.Scanner;

    public class BookSuggestion{

    static ArrayList<String> books = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void suggestBook(){


    if(books.isEmpty()){
       System.out.println("No books available to suggest!");
       return;
     }

    while (true){
    int randomBookIndex = random.nextInt(books.size());
    String randomBook = books.get(randomBookIndex);
    int randomPage = random.nextInt(100) + 1;

    System.out.println("Book for the Day: ");
    System.out.println(" Book title: " + randomBook);
    System.out.println(" Page: " + randomPage);

    System.out.print("Would you like another suggestion? (yes/ no): ");
    String userChoice = input.nextLine().trim();

    if(userChoice.equals("no")){
       System.out.println("ok! Going back to main menu: ");
       break;

    }else if(!userChoice.equals("yes")){    
       System.out.println("Invalid input ! please type yes or no.");
            }
        }
 }             
 
    public static void addBook(){
    
    System.out.print("Enter the book tittle: ");
    String newBook = input.nextLine().trim();    
    
    if(books.contains(newBook)){
       System.out.print("Book already exists! ");

    }else{

    books.add(newBook);

    System.out.print("Book added successfully!");

        }

    }
    
    public static void removeBook(){
    
    System.out.println("Enter the book tittle to remove");
    String removeBook = input.nextLine().trim();

    if(books.contains(removeBook)){
        books.remove(removeBook);
    System.out.println("Book remove successfully!");
    }else{
    System.out.print("Book not found!");
    }
}

    public static void updateBook(){

    System.out.println("Enter the old tittle");
    String oldTittle = input.nextLine().trim();
    
    System.out.println("Enter the new tittle: ");
    String newTittle = input.nextLine().trim();

    if(books.contains(oldTittle)){
       int index = books.indexOf(oldTittle);
       books.set(index, newTittle);

    System.out.println("Book updated successfully: ");
    }else {
    System.out.println("Book not found");
    }
}
    
    public static void showAllBooks(){
    
    System.out.println("Print all Books");
    for(int count = 0; count < books.size(); count++){
        System.out.println((count + 1 ) + ". " + books.get(count));
    }
}

       public static void main(String[]args){
        
        books.add("The Hobbit");
        books.add("The Mystery");
        books.add("Brave Kingdom");
        books.add("Animal Farm");
        System.out.println("Welcome to the Book Suggestion System!");
    while(true) {
    
    System.out.println("1. Get Suggestions:  ");
    System.out.println("2. Add book: ");
    System.out.println("3. Remove Book: ");    
    System.out.println("4. update Book:  ");
    System.out.println("5. Show All Books : ");

    System.out.print("Enter operation: ");

    String userChoice = input.nextLine().trim();


    if(userChoice.equals("1")){
        suggestBook();        
    }else if(userChoice.equals("2")){
        addBook();
    }else if(userChoice.equals("3")){
        removeBook();
    }else if(userChoice.equals("4")){
        updateBook();
    }else if(userChoice.equals("5")){
        showAllBooks();    
    }else{
        System.out.println("Invalid option, try again!");

                        }        

                }

        }

 }





































