package com.Clinica.doctor.service;

// Importa el modelo 
import com.Clinica.doctor.model.Doctor;

// Importa el repositorio
import com.Clinica.doctor.repository.DoctorRepository;

// Importa listas
import java.util.List;

// Importa anotaciones de Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Marca esta clase como servicio
@Service

public class DoctorService {

    // Inyecta el repositorio
    @Autowired
    private DoctorRepository doctorRepository;

    // Listar doctores
    public List<Doctor> listar() {
        return doctorRepository.listar();
    }

    // Guardar producto (con validaciones)
    public String guardar(Doctor doctor) {

        // Validar que no exista otro producto con el mismo nombre
        // Método que recibe un Doctor y retorna un mensaje (String)
   
        // Obtiene todos los doctores desde el repository
        List<Doctor> lista = doctorRepository.listar();
        // Recorre cada doctor existente
        for (Doctor p : lista) {
             // Compara nombres sin importar mayúsculas/minúsculas
            if (p.getNombre().equalsIgnoreCase(doctor.getNombre())) {
                 //  Si encuentra uno igual, detiene el proceso y devuelve mensaje
                return "El doctor ya existe";
            }
        }
          // Si pasa la validación, guarda el nuevo doctor
        doctorRepository.guardar(doctor);
        // Devuelve mensaje de éxito
        return "Doctor agregado correctamente";
    }
}
