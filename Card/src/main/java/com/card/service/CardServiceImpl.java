package com.card.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.card.dto.CardDto;
import com.card.entity.Card;
import com.card.enums.BankInfo;
import com.card.enums.CardStatus;
import com.card.exception.ResourceNotFoundException;
import com.card.mapper.CardMapper;
import com.card.repostory.CardRepository;

@Service
public class CardServiceImpl implements CardService {

    private final CardRepository repo;

    public CardServiceImpl(CardRepository repo) {
        this.repo = repo;
    }

    @Override
    public void issueCard(CardDto dto) {

        Card c = CardMapper.toEntity(dto);

        c.setCardNumber("CARD" + new Random().nextInt(99999999));
        c.setExpiryDate(LocalDate.now().plusYears(5));
        c.setCvv(new Random().nextInt(900) + 100);
        c.setStatus(CardStatus.ACTIVE);
        c.setBranch(BankInfo.MAIN_BRANCH);
        c.setIssuedBy(BankInfo.BANK_NAME);
        repo.save(c);
    }

    @Override
    public Card getCard(Long cardId) {
        return repo.findById(cardId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Card not found with id: " + cardId
                )
            );
    }

    @Override
    public List<Card> getAllCards() {
        return repo.findAll();
    }

    @Override
    public List<Card> getCardsByCustomer(Long customerId) {
        return repo.findByCustomerId(customerId);
    }

    @Override
    public void blockCard(Long cardId) {
        Card c = getCard(cardId);
        c.setStatus(CardStatus.BLOCKED);
        repo.save(c);
    }

    @Override
    public void activateCard(Long cardId) {
        Card c = getCard(cardId);
        c.setStatus(CardStatus.ACTIVE);
        repo.save(c);
    }

    @Override
    public void updateLimit(Long cardId, double newLimit) {
        Card c = getCard(cardId);
        c.setCreditLimit(newLimit);
        c.setAvailableLimit(newLimit - c.getUsedLimit());
        repo.save(c);
    }

    @Override
    public void deleteCard(Long cardId) {
        Card c = getCard(cardId);
        repo.delete(c);
    }
}
