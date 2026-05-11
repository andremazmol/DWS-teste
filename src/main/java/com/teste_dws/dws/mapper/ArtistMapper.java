package com.teste_dws.dws.mapper;

import com.teste_dws.dws.DTO.ArtistListedResponseDTO;
import com.teste_dws.dws.DTO.ArtistResponseDTO;
import com.teste_dws.dws.Entity.Artist;

public interface ArtistMapper {

    ArtistListedResponseDTO toListedResponseDto(Artist artist);

    ArtistResponseDTO toResponseDto(Artist artist);

    Artist toEntity(ArtistResponseDTO dto);


}
