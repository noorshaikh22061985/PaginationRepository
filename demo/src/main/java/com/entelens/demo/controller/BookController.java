package com.entelens.demo.controller;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.entelens.demo.dto.Employee;
import com.entelens.demo.service.BookService;

@Controller
public class BookController {

	//@Autowired
	 private final BookService service;

	    public BookController(BookService service) {
	        this.service = service;
	    }

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "APP IS RUNNING";
    }

    
    @GetMapping
    public Page<BookDto> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
    	
    	Page<BookDto> page = service.getBooks(pageable);
        return service.getBooks(PageRequest.of(page, size));
    }
}
