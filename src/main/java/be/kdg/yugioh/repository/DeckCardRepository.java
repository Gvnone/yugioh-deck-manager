package be.kdg.yugioh.repository;

import be.kdg.yugioh.domain.DeckCard;
import be.kdg.yugioh.domain.DeckCardId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeckCardRepository extends JpaRepository<DeckCard, DeckCardId> {
}
