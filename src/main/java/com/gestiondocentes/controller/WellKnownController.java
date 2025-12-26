package com.gestiondocentes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para manejar solicitudes de Chrome DevTools y otros clientes.
 * Proporciona respuestas apropiadas para recursos .well-known
 */
@RestController
@RequestMapping("/.well-known")
public class WellKnownController {

    /**
     * Maneja solicitudes de Chrome DevTools para app-specific metadata
     * Retorna 204 No Content de forma silenciosa sin registrar errores
     */
    @GetMapping("/appspecific/com.chrome.devtools.json")
    public ResponseEntity<Void> chromeDevtools() {
        return ResponseEntity.noContent().build();
    }
}
