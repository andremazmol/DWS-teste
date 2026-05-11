package com.teste_dws.dws.service;

import com.teste_dws.dws.DTO.ArtistResponseDTO;
import com.teste_dws.dws.Entity.Artist;
import com.teste_dws.dws.gateway.ArtistGateway;
import com.teste_dws.dws.mapper.ArtistMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistInfoService {

    private final ArtistGateway artistGateway;
    private final ArtistMapper artistMapper;

    public ArtistResponseDTO getArtistInfo(String artistId) {

        return artistMapper.toResponseDto(findArtistById(artistGateway.getArtists(), artistId));

    }

    private Artist findArtistById(List<Artist> artists, String artistId) {
        return artists.stream()
                .filter(artist -> artist.getId()
                        .equals(artistId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Artist not found"));
    }
}
