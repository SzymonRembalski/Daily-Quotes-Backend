package com.example.demo;

import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/Quotes")
    public Quote addQuote (@RequestBody Quote quote) {
        return quoteRepository.save(quote);
    }

    @DeleteMapping("/Quotes/{id}")
    public void deleteQuote (@PathVariable Integer id) {
        quoteRepository.deleteById(id);
    }

    @PutMapping("/Quotes/{id}")
    public Quote updateQuote (@RequestBody Quote quote, @PathVariable Integer id) {
        quote.setId(id);
        return quoteRepository.save(quote);
    }

}
