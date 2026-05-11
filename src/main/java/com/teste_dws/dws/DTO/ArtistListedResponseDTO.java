package com.teste_dws.dws.DTO;

import java.io.Serializable;

public record ArtistListedResponseDTO(String id,
                                      String name,
                                      String image,
                                      Long numPlays) implements Serializable {
}
