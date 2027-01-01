package be.kdg.yugioh.repository;

import java.util.List;
import java.util.Optional;

import be.kdg.yugioh.domain.Deck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DeckRepository extends JpaRepository<Deck, Integer> {
    @Query("FROM Deck d LEFT JOIN FETCH d.duelist LEFT JOIN FETCH d.deckCards dc LEFT JOIN FETCH dc.card")
    List<Deck> findDecksWithDuelistAndCards();

    @Query("FROM Deck d LEFT JOIN FETCH d.duelist LEFT JOIN FETCH d.deckCards dc LEFT JOIN FETCH dc.card WHERE d.id = :id")
    Optional<Deck> findDeckWithDuelistAndCards(@Param("id") int id);

    @Query("SELECT DISTINCT d FROM Deck d LEFT JOIN FETCH d.deckCards dc LEFT JOIN FETCH dc.card WHERE d.duelist.id = :duelistId")
    List<Deck> findDecksWithCardsByDuelistId(@Param("duelistId") int duelistId);

    @Query("""
        FROM Deck d JOIN FETCH d.duelist
        WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%'))
        """)
    List<Deck> searchDecksByNameContainingIgnoreCase(@Param("name") String name);
}
