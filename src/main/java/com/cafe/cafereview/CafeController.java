package com.cafe.cafereview;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cafes")
public class CafeController {

    private final CafeRepository cafeRepository;

    public CafeController(CafeRepository cafeRepository) {
        this.cafeRepository = cafeRepository;
    }

    @GetMapping
    public List<Cafe> getAllCafes() {
        return cafeRepository.findAll();
    }

    @PostMapping
    public Cafe addCafe(@RequestBody Cafe cafe) {
        return cafeRepository.save(cafe);
    }

    @GetMapping("/search")
    public List<Cafe> searchCafes(@RequestParam String keyword) {
        return cafeRepository.findByCafeNameContainingIgnoreCaseOrLocationContainingIgnoreCase(
                keyword, keyword
        );
    }

    @GetMapping("/check")
    public boolean checkCafe(@RequestParam String cafeName) {
        return cafeRepository.existsByCafeNameIgnoreCase(cafeName);
    }
    
}