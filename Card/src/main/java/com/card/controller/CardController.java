package com.card.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.card.config.CardConfig;
import com.card.dto.CardDto;
import com.card.entity.Card;
import com.card.service.CardService;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService service;
    private final CardConfig config;

    public CardController(CardService service, CardConfig config) {
        this.service = service;
        this.config = config;
    }

    @PostMapping("/issue")
    public String issue(@Valid @RequestBody CardDto dto) {
        service.issueCard(dto);
        return "Card issued successfully";
    }

    @GetMapping("/{id}")
    public Card get(@PathVariable Long id) {
        return service.getCard(id);
    }

    @GetMapping
    public List<Card> getAll() {
        return service.getAllCards();
    }

    @GetMapping("/customer/{id}")
    public List<Card> getByCustomer(@PathVariable Long id) {
        return service.getCardsByCustomer(id);
    }

    @PutMapping("/{id}/block")
    public String block(@PathVariable Long id) {
        service.blockCard(id);
        return "Card blocked";
    }

    @PutMapping("/{id}/activate")
    public String activate(@PathVariable Long id) {
        service.activateCard(id);
        return "Card activated";
    }

    @PutMapping("/{id}/limit/{limit}")
    public String updateLimit(@PathVariable Long id,
                              @PathVariable double limit) {
        service.updateLimit(id, limit);
        return "Limit updated";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteCard(id);
        return "Card deleted";
    }

    //CONFIG API
    @GetMapping("/config")
    public CardConfig getConfig() {
        return config;
    }
}