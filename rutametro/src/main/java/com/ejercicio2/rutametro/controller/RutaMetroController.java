package com.ejercicio2.rutametro.controller;
import com.ejercicio2.rutametro.model.RutaMetro;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class RutaMetroController {

    @GetMapping("/rutas")
    public List<RutaMetro> obtenerRutas() {
        return Arrays.asList(
                new RutaMetro("Línea A", "La Estrella", "Niquía"),
                new RutaMetro("Línea B", "San Antonio", "San Javier"),
                new RutaMetro("Línea L", "Acevedo", "Santo Domingo")
        );
    }
}