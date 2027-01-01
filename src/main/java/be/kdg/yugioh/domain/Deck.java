package be.kdg.yugioh.domain;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Decks")
public class Deck {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deck_id")
    private Integer id;

    @Column(name = "deck_name")
    private String name;

    @Column(name = "created_on")
    private LocalDate createdOn;

    @Column(name = "archetype")
    private String archetype;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "duelist_id", referencedColumnName = "duelist_id")
    private Duelist duelist;

    @OneToMany(mappedBy = "deck", fetch = FetchType.LAZY)
    private List<DeckCard> deckCards;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(final LocalDate createdOn) {
        this.createdOn = createdOn;
    }

    public String getArchetype() {
        return archetype;
    }

    public void setArchetype(final String archetype) {
        this.archetype = archetype;
    }

    public Duelist getDuelist() {
        return duelist;
    }

    public void setDuelist(final Duelist duelist) {
        this.duelist = duelist;
    }

    public List<DeckCard> getDeckCards() {
        return deckCards;
    }

    public void setDeckCards(final List<DeckCard> deckCards) {
        this.deckCards = deckCards;
    }
}
