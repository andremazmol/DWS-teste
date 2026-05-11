package com.teste_dws.dws.DTO;

import java.io.Serializable;
import java.util.List;

public record ArtistResponseDTO(String id,
                                String name,
                                String image,
                                String genre,
                                String biography,
                                Long numPlays,
                                List<String> albums) implements Serializable {
}
