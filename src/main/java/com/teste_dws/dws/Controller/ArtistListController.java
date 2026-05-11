package com.teste_dws.dws.Controller;

import com.teste_dws.dws.DTO.ArtistListedResponseDTO;
import com.teste_dws.dws.enums.ArtistOrderBy;
import com.teste_dws.dws.service.ArtistListService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/list")
@RequiredArgsConstructor
public class ArtistListController {

    private final ArtistListService artistListService;

    @GetMapping
    public List<ArtistListedResponseDTO> getArtistsList(
            @RequestParam(required = false) ArtistOrderBy orderBy,
            @RequestParam(required = false) String artistSearch) {
        return artistListService.getArtistsList(orderBy, artistSearch);
    }
}
