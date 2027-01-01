package be.kdg.yugioh.domain;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Duelists")
public class Duelist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "duelist_id")
    private Integer id;

    @Column(name = "duelist_name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "title")
    private Rank title;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "win_rate")
    private double winRate;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "password")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    @OneToMany(mappedBy = "duelist", fetch = FetchType.LAZY)
    private List<Deck> decks;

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

    public Rank getTitle() {
        return title;
    }

    public void setTitle(final Rank title) {
        this.title = title;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(final LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(final double winRate) {
        this.winRate = winRate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(final Role role) {
        this.role = role;
    }

    public List<Deck> getDecks() {
        return decks;
    }

    public void setDecks(final List<Deck> decks) {
        this.decks = decks;
    }
}
