package be.kdg.yugioh.repository;

import java.util.Optional;

import be.kdg.yugioh.domain.Duelist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DuelistRepository extends JpaRepository<Duelist, Integer> {
    @Query("SELECT DISTINCT d FROM Duelist d LEFT JOIN FETCH d.decks WHERE d.id = :id")
    Optional<Duelist> findDuelistByIdWithDecks(@Param("id") final int id);

    Optional<Duelist> findByEmail(String email);

    @Query("SELECT DISTINCT d FROM Duelist d LEFT JOIN FETCH d.decks WHERE d.email = :email")
    Optional<Duelist> findDuelistByEmailWithDecks(@Param("email") String email);
}
