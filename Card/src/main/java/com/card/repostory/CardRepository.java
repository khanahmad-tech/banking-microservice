package com.card.repostory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.entity.Card;

public interface CardRepository extends JpaRepository<Card, Long>{

	List<Card> findByCustomerId(long customerId);
}
