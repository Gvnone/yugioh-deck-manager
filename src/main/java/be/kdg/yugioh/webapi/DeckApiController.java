package be.kdg.yugioh.webapi;

import java.util.List;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.security.CustomUser;
import be.kdg.yugioh.service.DeckService;
import be.kdg.yugioh.webapi.dto.AddDeckClientDto;
import be.kdg.yugioh.webapi.dto.AddDeckDto;
import be.kdg.yugioh.webapi.dto.CardDto;
import be.kdg.yugioh.webapi.dto.CardMapper;
import be.kdg.yugioh.webapi.dto.DeckDto;
import be.kdg.yugioh.webapi.dto.DeckMapper;
import be.kdg.yugioh.webapi.dto.PatchDeckDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/decks")
public class DeckApiController {
    private final DeckService deckService;
    private final DeckMapper deckMapper;
    private final CardMapper cardMapper;

    public DeckApiController(final DeckService deckService,
                             final DeckMapper deckMapper,
                             final CardMapper cardMapper) {
        this.deckService = deckService;
        this.deckMapper = deckMapper;
        this.cardMapper = cardMapper;
    }

    @GetMapping
    public List<DeckDto> searchDecks(@RequestParam("query") final String query) {
        return deckService.search(query).stream().map(deckMapper::map).toList();
    }

    @GetMapping("/{id}/cards")
    public ResponseEntity<List<CardDto>> getCards(@PathVariable final int id) {
        return ResponseEntity.ok(deckService.getCards(id)
            .stream()
            .map(cardMapper::map)
            .toList());
    }

    @PostMapping("/client")
    public ResponseEntity<DeckDto> addFromClient(@RequestBody @Valid final AddDeckClientDto addDeckClientDto) {
        final Deck deck = deckService.add(
            addDeckClientDto.duelistId(),
            addDeckClientDto.name(),
            addDeckClientDto.archetype());
        return ResponseEntity.status(HttpStatus.CREATED).body(deckMapper.map(deck));
    }

    @PostMapping
    public ResponseEntity<DeckDto> add(
        @AuthenticationPrincipal final CustomUser currentUser,
        @RequestBody @Valid final AddDeckDto addDeckDto
    ) {
        final int duelistId = currentUser.getDuelistId();
        final Deck deck = deckService.add(
            duelistId,
            addDeckDto.name(),
            addDeckDto.archetype(),
            addDeckDto.cardIds() == null ? List.of() : addDeckDto.cardIds());
        return ResponseEntity.status(HttpStatus.CREATED).body(deckMapper.map(deck));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DeckDto> patch(@PathVariable final int id,
                                         @RequestBody final PatchDeckDto dto) {
        return ResponseEntity.ok(deckMapper.map(deckService.patch(
            id,
            dto.name(),
            dto.archetype(),
            dto.createdOn()
        )));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable final int id) {
        deckService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
