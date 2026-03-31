package com.card.service;

import java.util.List;

import com.card.dto.CardDto;
import com.card.entity.Card;

public interface CardService {

	 void issueCard(CardDto dto);

	    Card getCard(Long cardId);

	    List<Card> getAllCards();

	    List<Card> getCardsByCustomer(Long customerId);

	    void blockCard(Long cardId);

	    void activateCard(Long cardId);

	    void updateLimit(Long cardId, double newLimit);

	    void deleteCard(Long cardId);
}
