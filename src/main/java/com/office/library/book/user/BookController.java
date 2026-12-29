package com.office.library.book.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

//@Controller("user.BookController")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {
	
	final private String CLASS_NAME = "[BookController]";
	
	final private BookService bookService;
	
	
	/*
	public BookController(BookController bookController) {
		this.bookService
	}
	*/
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm() {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "admin/book/register_book_form";
		
		return nextPage;
	}

}
