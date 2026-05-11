package com.teste_dws.dws.service;

import com.teste_dws.dws.DTO.ArtistListedResponseDTO;
import com.teste_dws.dws.Entity.Artist;
import com.teste_dws.dws.enums.ArtistOrderBy;
import com.teste_dws.dws.gateway.ArtistGateway;
import com.teste_dws.dws.mapper.ArtistMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistListService {

    private final ArtistMapper artistMapper;
    private final ArtistGateway artistGateway;

    public List<ArtistListedResponseDTO> getArtistsList(ArtistOrderBy orderBy, String artistSearch) {

        List<Artist> artists = new ArrayList<>(artistGateway.getArtists());

        if (artistSearch != null && !artistSearch.isBlank()) filterArtists(artists, artistSearch);

        if (orderBy != null) sortArtists(artists, orderBy);

        return artists.stream()
                .map(artistMapper::toListedResponseDto)
                .toList();


    }

    private void sortArtists(List<Artist> artists, ArtistOrderBy orderBy) {

            switch (orderBy) {

                case NAME -> artists.sort(
                        Comparator.comparing(Artist::getName)
                );

                case NUMPLAYS -> artists.sort(
                        Comparator.comparing(Artist::getNumPlays)
                                .reversed()
                );
            }
    }

    private void filterArtists(List<Artist> artists, String artistSearch) {
        artists.removeIf(artist ->
                artist.getName() == null ||
                        !artist.getName()
                                .toLowerCase()
                                .contains(artistSearch.toLowerCase())
        );
    }
}
