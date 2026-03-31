package com.card.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

import com.card.enums.CardCategory;
import com.card.enums.CardStatus;
import com.card.enums.CardType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Card extends BaseEntity {

    @Id
    @GeneratedValue
    private Long cardId;

    private String cardNumber;

    @Enumerated(EnumType.STRING)
    private CardType cardType;

    @Enumerated(EnumType.STRING)
    private CardCategory cardCategory;

    private double creditLimit;
    private double availableLimit;
    private double usedLimit;

    private String cardHolderName;
    private LocalDate expiryDate;
    private int cvv;

    @Enumerated(EnumType.STRING)
    private CardStatus status;

    private Long customerId;
    private String branch;
    private String issuedBy;
}
