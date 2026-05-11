package com.teste_dws.dws.service;

import com.teste_dws.dws.DTO.ArtistResponseDTO;
import com.teste_dws.dws.Entity.Artist;
import com.teste_dws.dws.gateway.ArtistGateway;
import com.teste_dws.dws.mapper.ArtistMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArtistInfoServiceTest {

    @Mock
    private ArtistGateway artistGateway;

    @Mock
    private ArtistMapper artistMapper;

    @InjectMocks
    private ArtistInfoService artistInfoService;

    @Test
    void shouldReturnArtistInfo() {

        Artist artist = new Artist(
                "1",
                "Nickelback",
                "image-url",
                "rock",
                "biography",
                1000L,
                List.of("album-1")
        );

        ArtistResponseDTO responseDTO =
                new ArtistResponseDTO(
                        "1",
                        "Nickelback",
                        "image-url",
                        "rock",
                        "biography",
                        1000L,
                        List.of("album-1")
                );

        when(artistGateway.getArtists())
                .thenReturn(List.of(artist));

        when(artistMapper.toResponseDto(any(Artist.class)))
                .thenReturn(responseDTO);

        ArtistResponseDTO result =
                artistInfoService.getArtistInfo("1");

        assertNotNull(result);

        assertEquals(
                "1",
                result.id()
        );

        assertEquals(
                "Nickelback",
                result.name()
        );

        verify(artistGateway, times(1))
                .getArtists();

        verify(artistMapper, times(1))
                .toResponseDto(any(Artist.class));
    }

    @Test
    void shouldThrowExceptionWhenArtistIsNotFound() {

        when(artistGateway.getArtists())
                .thenReturn(List.of());

        RuntimeException exception =
                assertThrows(
                        RuntimeException.class,
                        () -> artistInfoService.getArtistInfo("999")
                );

        assertEquals(
                "Artist not found",
                exception.getMessage()
        );

        verify(artistGateway, times(1))
                .getArtists();

        verify(artistMapper, never())
                .toResponseDto(any(Artist.class));
    }

    @Test
    void shouldFindCorrectArtistById() {

        Artist artist1 = new Artist(
                "1",
                "Nickelback",
                "",
                "",
                "",
                100L,
                List.of()
        );

        Artist artist2 = new Artist(
                "2",
                "Bon Jovi",
                "",
                "",
                "",
                200L,
                List.of()
        );

        ArtistResponseDTO responseDTO =
                new ArtistResponseDTO(
                        "2",
                        "Bon Jovi",
                        "",
                        "",
                        "",
                        200L,
                        List.of()
                );

        when(artistGateway.getArtists())
                .thenReturn(List.of(artist1, artist2));

        when(artistMapper.toResponseDto(any(Artist.class)))
                .thenReturn(responseDTO);

        ArtistResponseDTO result =
                artistInfoService.getArtistInfo("2");

        assertEquals(
                "2",
                result.id()
        );

        assertEquals(
                "Bon Jovi",
                result.name()
        );
    }

}