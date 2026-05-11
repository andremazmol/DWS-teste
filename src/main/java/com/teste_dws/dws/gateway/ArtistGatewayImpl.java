package com.teste_dws.dws.gateway;

import com.teste_dws.dws.Entity.Artist;
import com.teste_dws.dws.client.ArtistClient;
import com.teste_dws.dws.mapper.ArtistMapper;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ArtistGatewayImpl implements ArtistGateway{

    private final ArtistClient artistClient;
    private final ArtistMapper artistMapper;

    @Override
    @Cacheable(value = "artists")
    public List<Artist> getArtists() {

        try {

            return artistClient.getArtists()
                    .stream()
                    .map(artistMapper::toEntity)
                    .toList();

        }  catch (FeignException.ServiceUnavailable ex) {

            throw new RuntimeException(
                    "Artist provider is unavailable",
                    ex
            );

        } catch (FeignException ex) {

            throw new RuntimeException(
                    "Error communicating with artist provider",
                    ex
            );

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Unexpected error while retrieving artists",
                    ex
            );
        }
    }
}
