package com.Clinica.doctor.repository;

import com.Clinica.doctor.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class DoctorRepository {

    // Lista en memoria
    private List<Doctor> listaDoctors = new ArrayList<>();

    // Simula auto incremento del ID
    private Integer contadorId = 1;

    // Constructor con datos de prueba
    public DoctorRepository() {
       listaDoctors.add(new Doctor(contadorId++, "Juan", "Garcia", 15000.0));
       listaDoctors.add(new Doctor(contadorId++, "Pedro", "Suarez", 13000.0));
       listaDoctors.add(new Doctor(contadorId++, "Pablo", "Saa", 10000.0));
       
    }

    // Listar todos los doctotres
    public List<Doctor> listar() {
        return listaDoctors;
    }

     // Guardar doctores
    public Doctor guardar(Doctor doctor) {// Recibe un objeto Doctor y retorna un Doctor
        doctor.setId(contadorId++);       // Asigna un ID único al doctor
        listaDoctors.add(doctor);        // Agrega el doctor a la lista en memoria (simula una BD)
        return doctor;                  //  Devuelve el doctor ya guardado con su ID asignado
    }
    

}
