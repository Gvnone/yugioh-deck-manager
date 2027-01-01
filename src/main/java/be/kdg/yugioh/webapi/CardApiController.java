package be.kdg.yugioh.webapi;

import java.util.List;

import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.service.CardService;
import be.kdg.yugioh.webapi.dto.AddCardClientDto;
import be.kdg.yugioh.webapi.dto.CardDto;
import be.kdg.yugioh.webapi.dto.CardMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cards")
public class CardApiController {
    private final CardService cardService;
    private final CardMapper cardMapper;

    public CardApiController(final CardService cardService, final CardMapper cardMapper) {
        this.cardService = cardService;
        this.cardMapper = cardMapper;
    }

    @GetMapping
    public List<CardDto> getCards() {
        return cardService.getAll().stream().map(cardMapper::map).toList();
    }

    @PostMapping("/client")
    public ResponseEntity<CardDto> addFromClient(@RequestBody @Valid final AddCardClientDto dto) {
        final Card card = cardService.add(
            dto.name(),
            dto.attack(),
            dto.defense(),
            dto.level(),
            dto.attribute(),
            dto.cardType(),
            dto.artist(),
            dto.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(cardMapper.map(card));
    }
}
