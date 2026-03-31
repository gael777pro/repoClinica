package com.Clinica.doctor.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Clinica.doctor.model.Doctor;
import com.Clinica.doctor.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/listar")
    public ResponseEntity<List<Doctor>> listar(){
        return ResponseEntity.ok(doctorService.listar());
    }

    @PostMapping("/crear")
public ResponseEntity<?> crear(@Valid @RequestBody Doctor doctor, BindingResult result){
    
    if (result.hasErrors()){
        Map<String, String> errores = new HashMap<>();

        result.getFieldErrors().forEach(error ->
            errores.put(error.getField(), error.getDefaultMessage())
        );

        // ¡IMPORTANTE! Debes retornar aquí los errores con un status 400 (Bad Request)
        return ResponseEntity.badRequest().body(errores);
    }

    try {
        String mensaje = doctorService.guardar(doctor);
        return ResponseEntity.status(201).body(mensaje);
    } catch (Exception e) {
        return ResponseEntity.status(500).body("Error al crear el doctor: " + e.getMessage());
    }
}
}
