package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Cards;

import java.util.List;
import java.util.Optional;

public interface CardsService {

    List<Cards> findByCustomerId(long customerId);

    List<Cards> findAll();
    Optional<Cards> findById(long cardId);
    Cards save(Cards cards);
    void deleteById(long cardId);

}
