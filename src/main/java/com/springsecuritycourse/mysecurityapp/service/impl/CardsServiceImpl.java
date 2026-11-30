package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.Cards;
import com.springsecuritycourse.mysecurityapp.exception.CardsNotFoundException;
import com.springsecuritycourse.mysecurityapp.repository.CardsRepository;
import com.springsecuritycourse.mysecurityapp.service.CardsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardsServiceImpl implements CardsService {

    private final CardsRepository cardsRepository;

    public CardsServiceImpl(CardsRepository cardsRepository) {
        this.cardsRepository = cardsRepository;
    }

    @Override
    public List<Cards> findByCustomerId(long customerId) {

        List<Cards> cardsList = cardsRepository.findByCustomerId(customerId);

        if(cardsList.isEmpty()) {
            throw new CardsNotFoundException("You don't have any registered cards");
        }

        return cardsList;
    }

    @Override
    public List<Cards> findAll() {
        return List.of();
    }

    @Override
    public Optional<Cards> findById(long cardId) {
        return Optional.empty();
    }

    @Override
    public Cards save(Cards cards) {
        return null;
    }

    @Override
    public void deleteById(long cardId) {

    }


}
