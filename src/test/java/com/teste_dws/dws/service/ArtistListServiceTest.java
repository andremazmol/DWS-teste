package com.teste_dws.dws.service;

import com.teste_dws.dws.DTO.ArtistListedResponseDTO;
import com.teste_dws.dws.Entity.Artist;
import com.teste_dws.dws.enums.ArtistOrderBy;
import com.teste_dws.dws.gateway.ArtistGateway;
import com.teste_dws.dws.mapper.ArtistMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArtistListServiceTest {


    @Mock
    private ArtistMapper artistMapper;

    @Mock
    private ArtistGateway artistGateway;

    @InjectMocks
    private ArtistListService artistListService;

    @Test
    void shouldReturnArtistsOrderedByName() {

        List<Artist> artists = List.of(
                new Artist(
                        "1",
                        "Nickelback",
                        "",
                        "",
                        "",
                        100L,
                        List.of()
                ),
                new Artist(
                        "2",
                        "Bon Jovi",
                        "",
                        "",
                        "",
                        200L,
                        List.of()
                )
        );

        when(artistGateway.getArtists())
                .thenReturn(artists);

        when(artistMapper.toListedResponseDto(any(Artist.class)))
                .thenAnswer(invocation -> {

                    Artist artist = invocation.getArgument(0);

                    return new ArtistListedResponseDTO(
                            artist.getId(),
                            artist.getName(),
                            artist.getImage(),
                            artist.getNumPlays()
                    );
                });

        List<ArtistListedResponseDTO> result =
                artistListService.getArtistsList(
                        ArtistOrderBy.NAME,
                        null
                );

        assertEquals(2, result.size());

        assertEquals(
                "Bon Jovi",
                result.get(0).name()
        );

        assertEquals(
                "Nickelback",
                result.get(1).name()
        );
    }

    @Test
    void shouldReturnArtistsOrderedByNumPlays() {

        List<Artist> artists = List.of(
                new Artist(
                        "1",
                        "Nickelback",
                        "",
                        "",
                        "",
                        100L,
                        List.of()
                ),
                new Artist(
                        "2",
                        "Bon Jovi",
                        "",
                        "",
                        "",
                        500L,
                        List.of()
                )
        );

        when(artistGateway.getArtists())
                .thenReturn(artists);

        when(artistMapper.toListedResponseDto(any(Artist.class)))
                .thenAnswer(invocation -> {

                    Artist artist = invocation.getArgument(0);

                    return new ArtistListedResponseDTO(
                            artist.getId(),
                            artist.getName(),
                            artist.getImage(),
                            artist.getNumPlays()
                    );
                });

        List<ArtistListedResponseDTO> result =
                artistListService.getArtistsList(
                        ArtistOrderBy.NUMPLAYS,
                        null
                );

        assertEquals(2, result.size());

        assertEquals(
                "Bon Jovi",
                result.get(0).name()
        );

        assertEquals(
                500L,
                result.get(0).numPlays()
        );
    }

    @Test
    void shouldFilterArtistsByName() {

        List<Artist> artists = List.of(
                new Artist(
                        "1",
                        "Tenacious D",
                        "",
                        "",
                        "",
                        100L,
                        List.of()
                ),
                new Artist(
                        "2",
                        "Bon Jovi",
                        "",
                        "",
                        "",
                        500L,
                        List.of()
                )
        );

        when(artistGateway.getArtists())
                .thenReturn(artists);

        when(artistMapper.toListedResponseDto(any(Artist.class)))
                .thenAnswer(invocation -> {

                    Artist artist = invocation.getArgument(0);

                    return new ArtistListedResponseDTO(
                            artist.getId(),
                            artist.getName(),
                            artist.getImage(),
                            artist.getNumPlays()
                    );
                });

        List<ArtistListedResponseDTO> result =
                artistListService.getArtistsList(
                        null,
                        "ten"
                );

        assertEquals(1, result.size());

        assertEquals(
                "Tenacious D",
                result.get(0).name()
        );
    }

    @Test
    void shouldReturnAllArtistsWhenNoFilterAndNoSort() {

        List<Artist> artists = List.of(
                new Artist(
                        "1",
                        "Nickelback",
                        "",
                        "",
                        "",
                        100L,
                        List.of()
                ),
                new Artist(
                        "2",
                        "Bon Jovi",
                        "",
                        "",
                        "",
                        500L,
                        List.of()
                )
        );

        when(artistGateway.getArtists())
                .thenReturn(artists);

        when(artistMapper.toListedResponseDto(any(Artist.class)))
                .thenAnswer(invocation -> {

                    Artist artist = invocation.getArgument(0);

                    return new ArtistListedResponseDTO(
                            artist.getId(),
                            artist.getName(),
                            artist.getImage(),
                            artist.getNumPlays()
                    );
                });

        List<ArtistListedResponseDTO> result =
                artistListService.getArtistsList(
                        null,
                        null
                );

        assertEquals(2, result.size());
    }
}
