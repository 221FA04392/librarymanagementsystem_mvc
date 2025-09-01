package susmitha.com.librarymanagementsystem;

import java.util.Scanner;

import susmitha.com.librarymanagementsystem.BookController;
import susmitha.com.librarymanagementsystem.BookView;
import susmitha.com.librarymanagementsystem.Books;

public class App 
{
    public static void main( String[] args )
    {
    	
    	        Scanner sc = new Scanner(System.in);
    	        System.out.println("Enter Book ID:");
    	        int id = sc.nextInt();
    	        sc.nextLine();

    	        System.out.println("Enter Book Name:");
    	        String name = sc.nextLine();

    	        System.out.println("Enter Book Type:");
    	        String type = sc.nextLine();
    	        Books book = new Books(id, name, type);
    	        BookView view = new BookView();
    	        BookController controller = new BookController(book, view);
    	        controller.updateView();

    	        sc.close();
    	    }
    	

    }
