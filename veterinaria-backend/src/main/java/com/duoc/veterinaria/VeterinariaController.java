package com.duoc.veterinaria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VeterinariaController {

    // 1. ZONA DE INYECCIÓN (CONECTORES)
    // Aquí conectamos el controlador con los "repositorios" que hablan con la base de datos de Docker.
    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private CitaRepository citaRepository;

    // 2. ZONA DE RUTAS (APIs)

    // Ruta de prueba para verificar el Token
    @GetMapping("/api/privada/test")
    public String testPrivado() {
        return "¡Bienvenido a la zona secreta de la Veterinaria! Si ves esto, tu token funciona.";
    }

    // [Privada] API para registrar pacientes 
    // Recibe los datos del animal y los guarda en la tabla 'paciente' [cite: 14]
    @PostMapping("/api/privada/pacientes")
    public Paciente registrarPaciente(@RequestBody Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    // [Privada] API para programar citas 
    // Recibe fecha, hora, motivo y veterinario para guardarlos en la tabla 'cita' [cite: 14]
    @PostMapping("/api/privada/citas")
    public Cita programarCita(@RequestBody Cita cita) {
        return citaRepository.save(cita);
    }
}