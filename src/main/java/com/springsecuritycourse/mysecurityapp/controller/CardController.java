package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.Cards;
import com.springsecuritycourse.mysecurityapp.service.CardsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CardController {

    private final CardsService cardsService;

    public CardController(CardsService cardsService) {
        this.cardsService = cardsService;
    }

    @GetMapping("/myCards")
    public List<Cards> getCardDetails(@RequestParam long customerId) {
        return cardsService.findByCustomerId(customerId);
    }

}
