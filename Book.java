
package librarymanagement;


public class Book 
{
    int id ;
    String title;
    String author;
    boolean isavailable;

    public Book(int id, String title, String author) 
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isavailable=true;
    }
  
    void DisplayBook()
    {
        System.out.println("id :"+id);
         System.out.println("title name :"+title);
          System.out.println("author name :"+author);
           System.out.println("Status  : " + (isavailable ? "Available" : "Borrowed"));
        
    }
    void BorrowBook()
    {
        if(isavailable)
        {
            isavailable=false;
            System.out.println("the book is borrowed");
        }
        else
        {
             System.out.println("the book is already borrowed ");
          
        }
        
    }
    void ReturnBook()
    {
        if(!isavailable)
        {
            isavailable=true;
             System.out.println("book return successfully");
        }
        else
        {
             System.out.println("the book is already available");
        }
        
    }
    
    
    
}
