package com.teste_dws.dws.Controller;

import com.teste_dws.dws.DTO.ArtistResponseDTO;
import com.teste_dws.dws.service.ArtistInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/artist")
@RequiredArgsConstructor
public class ArtistController {

    private final ArtistInfoService artistInfoService;
    @GetMapping
    public ArtistResponseDTO getArtistInfo(
            @RequestParam(required = true) String artistId) {
        return artistInfoService.getArtistInfo(artistId);
    }
}
