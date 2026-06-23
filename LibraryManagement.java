
package librarymanagement;

import java.util.Scanner;
public class LibraryManagement 
{

    
    public static void main(String[] args) 
    {
        Scanner sc1=new Scanner(System.in);
        Scanner sc=new Scanner(System.in);
        Book bk[] =new Book[100];
        int count=0;
        boolean found=false;
        while(true)
        {
            System.out.println("1.Add new book");
            System.out.println("2.Display all books");
            System.out.println("3.Borrow book");
            System.out.println("4.Return book");
            System.out.println("5.exit");
            System.out.println("enter the option");
            int option=sc1.nextInt();
            switch(option)
            {
                case 1:
                {
                    System.out.println("1.Enter bookid");
                    int id=sc1.nextInt();
                    System.out.println("1.Enter Title");
                    String title=sc.nextLine();
                    System.out.println("Enter Author");
                    String author=sc.nextLine();
                     bk[count]=new Book(id,title,author);
                     count++;
                     System.out.println("Book Added Succesfuly");
                     break;
                     
                }
                case 2:
                {
                    if(count==0)
                    {
                        System.out.println("No Book is available");
                    }
                    else
                    {
                    System.out.println("Displaying All Books");
                    for(int i=0;i<count;i++)
                    {
                     bk[i].DisplayBook();
                    
                    }
                    }
                    break;
                    
                }
                case 3:
                    
                {
                   System.out.println("Enter the book id");
                   int id=sc1.nextInt();
                   for(int i=0;i<count;i++)
                   {
                       if(bk[i].id==id)
                       {
                           bk[i].BorrowBook();
                           found=true;
                           break;
                           
                       }
                   }
                   if(!found)
                   {
                         System.out.println("book not found");
                           
                   }
                   break;
                }
                case 4:
                {
                    System.out.println("enter the book id ");
                    int returnid=sc1.nextInt();
                    found =false;
                    for(int i=0;i<count;i++)
                    {
                        if(bk[i].id==returnid)
                            {
                                bk[i].ReturnBook();
                            }
                            
                    }
                    if(!found)
                    {
                        System.out.println("book not found");
                    }
                    break;
                    
                }
                case 5:
                {
                    System.out.println("exiting the program");
                    System.exit(0);
                
                }
                default:
                {
                    System.out.println("enter the correct option");
                }
                
                
            }
        }
        
       
        
    }
    
}
