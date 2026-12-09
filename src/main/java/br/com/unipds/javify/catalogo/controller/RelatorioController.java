package br.com.unipds.javify.catalogo.controller;

import br.com.unipds.javify.catalogo.domain.DuracaoFaixasAlbum;
import br.com.unipds.javify.catalogo.service.RelatorioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/duracao-faixas")
    public ResponseEntity<DuracaoFaixasAlbum> duracaoFaixas(@RequestParam String genero) {
        return ResponseEntity.ok(relatorioService.obterDuracaoFaixasAlbumByGenero(genero));
    }
}
