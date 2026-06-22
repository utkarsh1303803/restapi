package com.api.book.bootrestbook.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.api.book.bootrestbook.entities.Book;
@Component
public class BookService {
    private static List<Book> list = new ArrayList<>();
    static{
       list.add(new Book(12,"java dounder","xyz"));
        list.add(new Book(13,"java roadmap","abc"));
        list.add(new Book(14,"java complete","zsa"));
    }
// ALL BOOKS
    public List<Book> getAllBooks()
    {
        return list;

    }
    //single book
    public Book getBookById(int id)
    {
         Book b = null;
        try
        {
       
        for(Book book : list)
            
            {
                if(book.getId()==id)
                {
                    b=book;
                    break;
                }
            } }
            catch(Exception e){}
        
            return b;
        

    }
    //adding the book
    public Book addBook(Book b)
    {
        list.add(b);

return b;
    }
    public void deleteBook(int id)
    {
        
        for(Book b:list)
        {
            if(b.getId()==id)
                {
                    
                    list.remove(b);
                    break;
        }
    }
}
public Book updateBook(Book book , int BookId)
{
for(Book b : list)
{
    if(b.getId()==BookId)
    {
        int index = list.indexOf(b);
        list.set(index,book);
        return  list.get(index);
    }
}
return null;
}
}
