import java.util.Scanner;
import java.util.ArrayList;


abstract class User {
   protected String user_name;
   protected String user_id;
   protected String user_type;
   public String getUser_name() {
       return user_name;
   }
   public String getUser_id() {
       return user_id;
   }

   public String getUser_type() {
       return user_type;
   }
    public void login(){
        System.out.println("you have logined as "+user_type);
    }
    public void view_bookInfo(){
        System.out.println("the book info is");
    }
    public void Buy_a_copy(){
        System.out.println("you buyed a copy");
    }
    public void Borrow(){
        System.out.println("you boored this book ");
    }
    public void Return(){

        System.out.println("you retured this book");
    }
}
class Admin extends User{
    public Admin(){
    super.user_name="Owner";
    super.user_id="1111";
    super.user_type="admin";
    }
   
    @Override
    public void Buy_a_copy(){
        System.out.println("You Bought a copy without paying");
    }
    
    public void Manuplation(){
      System.out.println("you can able to manuplate the book in library.....");
    }

}
class Member extends User{
    public Member(String user_name,String user_id,String user_type){
        super.user_name=user_name;
        super.user_id=user_id;
        super.user_type=user_type;
    }
}

class Books{
    public String Book_name;
    public String author;
    public String publised_company;

    public Books(String Book_name,String author, String publised_company){
        this.Book_name=Book_name;
        this.author=author;
        this.publised_company=publised_company;
    }

    public void Info(){
    //   System.out.println("Book_name           Author           publised_company");
        System.out.println(Book_name+"           "+author+"           "+publised_company);
        
    }
   /* public String getName() {
        return Book_name;
    }
    public String getAuthor() {
        return author;
    }
    public String getPublised_company() {
        return publised_company;
    }
 */

}
class Borrow{
    String B_name;
    String B_id;
    String borrwed_date;
    String B_book_name;

    public Borrow(String B_name,String B_id,String borrowed_date,String B_book_name){
        
        this.B_name=B_name;
        this.B_id=B_id;
        this.borrwed_date=borrowed_date;
        this.B_book_name=B_book_name;

    }
    public void boroInfo(){
        System.out.println("==================================================");
        
        System.out.println();
        System.out.println("borrow name        "+B_name);
        System.out.println("borrow id          "+B_id);
        System.out.println("borrow date        "+borrwed_date);
        System.out.println("borrow book name   "+B_book_name);
        System.out.println();
        System.out.println("==================================================");
    }
}

public class Library{
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
     

       ArrayList<Member> arr=new ArrayList<>();
       arr.add(new Member("Manish","123","member"));
       arr.add(new Member("Akash","1098","member"));
       arr.add(new Member("Charan","3259","member"));
       arr.add(new Member("Sreeram","9811","member"));
       arr.add(new Member("Ram","30035","member"));

       ArrayList<Books> book=new ArrayList<>();
       book.add(new Books("Harry Potter","JK Rolling","21st Century"));
       book.add(new Books("Ios","Steave jobs","Apple"));
       book.add(new Books("Avengers","Tony Stark","Marvels"));
       book.add(new Books("Universe","Loki","TVA"));

       ArrayList<String> operation=new ArrayList<>();
       operation.add("See Available Book");
       operation.add("Borrow");
       operation.add("return");
       operation.add("Buy");
       operation.add("Borrow List");

       ArrayList<Borrow> boro=new ArrayList<>();

       int n=0;
      while(n<1){
       System.out.println("Please Login to use thid platform.....");
       System.out.println("enter your user name and user id");
       String un=sc.nextLine();
       String ui=sc.nextLine();
       
       for(int i=0;i<arr.size();i++){
        if(arr.get(i).user_name.equalsIgnoreCase(un) && arr.get(i).user_id.equalsIgnoreCase(ui)){
           System.out.println("Your succeslfully logged");
        }
       }

       System.out.println();
       System.out.println("THE OPERATION YOU CAN PERFORM");
       for(int j=0;j<operation.size();j++){
        System.out.print(operation.get(j)+"       ");

       }
       System.out.println();
       System.out.println("what you wanted to do? Enter in words");
       String op=sc.nextLine();

       if(op.trim().equalsIgnoreCase("see available book")){
        System.out.println("the books available are:-");
        for(int i=0;i<book.size();i++){
        book.get(i).Info();
       }
       }

       if(op.trim().equalsIgnoreCase("borrow")){
        System.out.println("the books available are:-");
        for(int i=0;i<book.size();i++){
        System.out.println(book.get(i).Book_name);
       }
       System.out.println("which one do you want");
       String b_name=sc.nextLine();

       for(int i=0;i<book.size();i++){
        if(book.isEmpty()){
            System.out.println("there is no books left");
        }
        if(book.get(i).Book_name.equalsIgnoreCase(b_name)){
            boro.add(new Borrow(un, ui, "10/06/2025", b_name));
            book.remove(i);
            break;
        }
       }
       
        }

        if(op.trim().equalsIgnoreCase("borrow list")){
             System.out.println("Borrowers List");
      for(int i=0;i<boro.size();i++){
        
          boro.get(i).boroInfo();
        }
      }
        }
      
       
        sc.close();
    }
}
