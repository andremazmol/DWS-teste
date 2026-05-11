package com.teste_dws.dws.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Artist implements Serializable {

    private String id;

    private String name;

    private String image;

    private String genre;

    private String biography;

    private Long numPlays;

    private List<String> albums;
}
