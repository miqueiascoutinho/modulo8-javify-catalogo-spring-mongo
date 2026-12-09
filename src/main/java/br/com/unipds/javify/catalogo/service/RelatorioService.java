package br.com.unipds.javify.catalogo.service;

import br.com.unipds.javify.catalogo.domain.DuracaoFaixasAlbum;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

@Service
public class RelatorioService {
    private final MongoTemplate mongoTemplate;

    public RelatorioService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public DuracaoFaixasAlbum obterDuracaoFaixasAlbumByGenero(String genero) {
        var pipeline = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("genero").regex(genero, "i")),
                Aggregation.unwind("faixas"),
                Aggregation.group()
                        .sum("faixas.duracao_segundos").as("totalDuracaoSegundos")
                        .count().as("totalFaixas")
        );

        return mongoTemplate.aggregate(pipeline, "albuns", DuracaoFaixasAlbum.class).getUniqueMappedResult();
    }
}

