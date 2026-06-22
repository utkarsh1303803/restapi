package com.api.book.bootrestbook.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.book.bootrestbook.Services.BookService;
import com.api.book.bootrestbook.entities.Book;

@RestController
public class BookController {
    @Autowired
private BookService bookservice;
 //@RequestMapping(value="/books",method=RequestMethod.GET)
//  @GetMapping("/books")
//     public List<Book> getBooks()
//     {
//       return this.bookservice.getAllBooks();

// }
@GetMapping("/books")
public ResponseEntity<List<Book>> getBooks()
{
   List<Book> list=bookservice.getAllBooks();
   if(list.size()<=0)
   {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }
     return ResponseEntity.ok(list);
}

@GetMapping("/books/{id}")
public ResponseEntity<Book> getBookBy(@PathVariable("id")int id)
{
    Book b= this.bookservice.getBookById(id);

   if(b==null)
   {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }
   return ResponseEntity.ok(b);
}

@PostMapping("/books")
public ResponseEntity<Book> addBook(@RequestBody Book book)
{
Book b = null;
try
{
   b = this.bookservice.addBook(book);
   System.out.println(b);
   return ResponseEntity.ok(b);
}
catch(Exception e)
{
e.printStackTrace();
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
}

}

@DeleteMapping("/books/{bookId}")
public ResponseEntity<Void> deletebook(@PathVariable("bookId")int bookId)
{
   try{
  this.bookservice.deleteBook(bookId);   
   return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

}
catch(Exception e)
{
e.printStackTrace();
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
}
}

@PutMapping("/books/{bookId}")
public  ResponseEntity<Book> updateBook(@RequestBody Book book,@PathVariable("bookId") int bookId)
{

   try
{
  this.bookservice.updateBook(book,bookId);  
  return ResponseEntity.ok().body(book);
}
catch(Exception e)
{
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
}
    
}
}