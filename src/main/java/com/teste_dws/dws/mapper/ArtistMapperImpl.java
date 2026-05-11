package com.teste_dws.dws.mapper;

import com.teste_dws.dws.DTO.ArtistListedResponseDTO;
import com.teste_dws.dws.DTO.ArtistResponseDTO;
import com.teste_dws.dws.Entity.Artist;
import org.springframework.stereotype.Component;

@Component
public class ArtistMapperImpl implements ArtistMapper {


    @Override
    public ArtistListedResponseDTO toListedResponseDto(Artist artist) {

        if (artist == null) {
            return null;
        }

        return new ArtistListedResponseDTO(
                artist.getId(),
                artist.getName(),
                artist.getImage(),
                artist.getNumPlays()
        );
    }

    @Override
    public ArtistResponseDTO toResponseDto(Artist artist) {

        if (artist == null) {
            return null;
        }

        return new ArtistResponseDTO(
                artist.getId(),
                artist.getName(),
                artist.getImage(),
                artist.getGenre(),
                artist.getBiography(),
                artist.getNumPlays(),
                artist.getAlbums()
        );
    }

    @Override
    public Artist toEntity(ArtistResponseDTO dto) {

        if (dto == null) {
            return null;
        }

        Artist artist = new Artist();

        artist.setId(dto.id());
        artist.setName(dto.name());
        artist.setImage(dto.image());
        artist.setGenre(dto.genre());
        artist.setBiography(dto.biography());
        artist.setNumPlays(dto.numPlays());
        artist.setAlbums(dto.albums());

        return artist;
    }

}
