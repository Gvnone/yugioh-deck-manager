package be.kdg.yugioh.controller.viewmodel;

import be.kdg.yugioh.domain.Attribute;
import be.kdg.yugioh.domain.Card;

public record CardViewModel(int id, String name, Attribute attribute, int level, String imageUrl) {
    public static CardViewModel from(final Card card) {
        return new CardViewModel(
            card.getId(),
            card.getName(),
            card.getAttribute(),
            card.getLevel(),
            card.getImageUrl());
    }
}
