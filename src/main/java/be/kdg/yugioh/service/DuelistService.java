package be.kdg.yugioh.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Rank;
import be.kdg.yugioh.domain.Role;
import be.kdg.yugioh.domain.exception.DuplicateEmailException;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.repository.DuelistRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class DuelistService {
    private final DuelistRepository duelistRepository;
    private final DeckService deckService;
    private final PasswordEncoder passwordEncoder;

    public DuelistService(final DuelistRepository duelistRepository,
                          final DeckService deckService,
                          final PasswordEncoder passwordEncoder) {
        this.duelistRepository = duelistRepository;
        this.deckService = deckService;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Duelist> getAll() {
        return duelistRepository.findAll();
    }

    public Duelist get(final int id) {
        return duelistRepository.findDuelistByIdWithDecks(id)
            .orElseThrow(() -> NotFoundException.forDuelist(id));
    }

    public Duelist getByEmail(final String email) {
        return duelistRepository.findDuelistByEmailWithDecks(email)
            .orElseThrow(() -> NotFoundException.forEmail(email));
    }

    public Duelist register(final String name, final String email, final String plainPassword) {
        if (duelistRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmailException(email);
        }
        final Duelist duelist = new Duelist();
        duelist.setName(name);
        duelist.setEmail(email);
        duelist.setPassword(passwordEncoder.encode(plainPassword));
        duelist.setTitle(Rank.Rookie);
        duelist.setBirthDate(LocalDate.of(2000, 1, 1));
        duelist.setWinRate(0.0);
        duelist.setImageUrl("/image/404.jpg");
        duelist.setRole(Role.DUELIST);
        duelistRepository.save(duelist);
        return duelist;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Duelist patch(final int id,
                         final String name,
                         final Rank title,
                         final Double winRate,
                         final String email,
                         final LocalDate birthDate) {
        final Duelist duelist = duelistRepository.findById(id)
            .orElseThrow(() -> NotFoundException.forDuelist(id));
        if (name != null) {
            duelist.setName(name);
        }
        if (title != null) {
            duelist.setTitle(title);
        }
        if (winRate != null) {
            duelist.setWinRate(winRate);
        }
        if (birthDate != null) {
            duelist.setBirthDate(birthDate);
        }
        if (email != null) {
            if (email.isBlank()) {
                duelist.setEmail(null);
            } else {
                duelistRepository.findByEmail(email).ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new DuplicateEmailException(email);
                    }
                });
                duelist.setEmail(email);
            }
        }
        return duelist;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Duelist add(final String name, final Rank title) {
        final Duelist duelist = new Duelist();
        duelist.setName(name);
        duelist.setTitle(title);
        duelist.setBirthDate(LocalDate.of(2000, 1, 1));
        duelist.setWinRate(0.0);
        duelist.setImageUrl("/image/404.jpg");
        duelistRepository.save(duelist);
        return duelist;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN') and principal.duelistId != #id")
    public void remove(final int id) {
        final Duelist duelist = get(id);
        if (duelist.getDecks() != null) {
            for (final var deck : new ArrayList<>(duelist.getDecks())) {
                deckService.remove(deck.getId());
            }
        }
        duelistRepository.deleteById(id);
    }
}
