package com.card.mapper;

import com.card.dto.CardDto;
import com.card.entity.Card;
import com.card.enums.CardCategory;
import com.card.enums.CardType;

public class CardMapper {

    // DTO → Entity
    public static Card toEntity(CardDto dto) {

        Card c = new Card();

        // String → Enum conversion
        c.setCardType(CardType.valueOf(dto.getCardType()));
        c.setCardCategory(CardCategory.valueOf(dto.getCardCategory()));

        c.setCreditLimit(dto.getCreditLimit());
        c.setAvailableLimit(dto.getCreditLimit());
        c.setUsedLimit(0);

        c.setCardHolderName(dto.getCardHolderName());
        c.setCustomerId(dto.getCustomerId());

        return c;
    }
}
