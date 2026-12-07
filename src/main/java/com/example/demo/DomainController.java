package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class DomainController {

    private final DomainRepository domainRepository;

    public DomainController(DomainRepository domainRepository){
        this.domainRepository = domainRepository;
    }

    @GetMapping("/Domain")
    public List<Domain> getAllDomains() {
        return domainRepository.findAll();
    }

    @PostMapping("/Domain")
    public Domain addDomain (@RequestBody Domain domain) {
        return domainRepository.save(domain);
    }

    @DeleteMapping("/Domain/{id}")
    public void deleteDomain (@PathVariable Integer id) {
        domainRepository.deleteById(id);
    }

    @PutMapping("/Domain/{id}")
    public Domain updateDomain (@RequestBody Domain domain, @PathVariable Integer id) {
        domain.setId(id);
        return domainRepository.save(domain);
    }

}
