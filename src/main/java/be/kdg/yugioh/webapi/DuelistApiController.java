package be.kdg.yugioh.webapi;

import be.kdg.yugioh.service.DuelistService;
import be.kdg.yugioh.webapi.dto.AddDuelistDto;
import be.kdg.yugioh.webapi.dto.DuelistDto;
import be.kdg.yugioh.webapi.dto.DuelistMapper;
import be.kdg.yugioh.webapi.dto.PatchDuelistDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/duelists")
public class DuelistApiController {
    private final DuelistService duelistService;
    private final DuelistMapper duelistMapper;

    public DuelistApiController(final DuelistService duelistService,
                                final DuelistMapper duelistMapper) {
        this.duelistService = duelistService;
        this.duelistMapper = duelistMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<DuelistDto> getById(@PathVariable("id") final int id) {
        return ResponseEntity.ok(duelistMapper.toDuelistDto(duelistService.get(id)));
    }

    @PostMapping
    public ResponseEntity<DuelistDto> add(@RequestBody @Valid final AddDuelistDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(duelistMapper.toDuelistDto(
            duelistService.add(dto.name(), dto.title())));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DuelistDto> patchById(@PathVariable("id") final int id,
                                                @RequestBody final PatchDuelistDto dto) {
        return ResponseEntity.ok(duelistMapper.toDuelistDto(duelistService.patch(
            id,
            dto.name(),
            dto.title(),
            dto.winRate(),
            dto.email(),
            dto.birthDate()
        )));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable("id") final int id) {
        duelistService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
