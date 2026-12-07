package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class QuoteController {

    private final QuoteRepository quoteRepository;

    public QuoteController(QuoteRepository quoteRepository){
        this.quoteRepository = quoteRepository;
    }

    @GetMapping("/Quotes")
    public List<Quote> getAllQuotes() {
        return quoteRepository.findAll();
    }

}
