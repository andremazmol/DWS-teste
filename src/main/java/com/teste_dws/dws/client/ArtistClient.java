package com.teste_dws.dws.client;

import com.teste_dws.dws.DTO.ArtistResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "artist-client", url = "${external.artists.url}")
public interface ArtistClient {

    @GetMapping("")
    List<ArtistResponseDTO> getArtists();
}
