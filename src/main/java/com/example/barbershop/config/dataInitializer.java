package com.example.barbershop.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.barbershop.entities.estadoServicio;
import com.example.barbershop.entities.medioPago;
import com.example.barbershop.entities.tipoUsuario;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.repository.estadoServicioRepository;
import com.example.barbershop.repository.medioPagoRepository;
import com.example.barbershop.repository.tipoUsuarioRepository;
import com.example.barbershop.repository.usuarioRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class dataInitializer implements CommandLineRunner {

    @Autowired
    private tipoUsuarioRepository tipoUsuarioRepository;

    @Autowired
    private medioPagoRepository medioPagoRepository;

    @Autowired
    private usuarioRepository usuarioRepository;

    @Autowired
    private estadoServicioRepository estadoServicioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        inicializarTiposUsuarioYAdmin();
        inicializarEstadosServicio();
        System.out.println("Aplicación lista en: http://localhost:8080/api");
    }

    private void inicializarTiposUsuarioYAdmin() {
        if (tipoUsuarioRepository.count() > 0) {
            return; // ya se ejecutó antes
        }

        System.out.println("Inicializando tipos de usuario y admin...");

        // ADMIN
        tipoUsuario admin = new tipoUsuario();
        admin.setTipoUsuario("ADMIN");
        admin.setActivo("S");
        tipoUsuario adminGuardado = tipoUsuarioRepository.save(admin);

        // BARBERO
        tipoUsuario barbero = new tipoUsuario();
        barbero.setTipoUsuario("BARBERO");
        barbero.setActivo("S");
        tipoUsuarioRepository.save(barbero);

        // CLIENTE
        tipoUsuario cliente = new tipoUsuario();
        cliente.setTipoUsuario("CLIENTE");
        cliente.setActivo("S");
        tipoUsuarioRepository.save(cliente);


            if (medioPagoRepository.count() == 0) {
            LocalDateTime ahora = LocalDateTime.now();

            medioPago tarjeta = new medioPago();
            tarjeta.setActivo("S");
            tarjeta.setFechaAlta(ahora);
            tarjeta.setMedioPago("TARJETA");
            medioPagoRepository.save(tarjeta);

            medioPago yape = new medioPago();
            yape.setActivo("S");
            yape.setFechaAlta(ahora);
            yape.setMedioPago("YAPE");
            medioPagoRepository.save(yape);

            medioPago plin = new medioPago();
            plin.setActivo("S");
            plin.setFechaAlta(ahora);
            plin.setMedioPago("PLIN");
            medioPagoRepository.save(plin);
        }
       
        Optional<usuario> adminExistente = usuarioRepository.findByCorreo("admin@barbershop.com");
        if (adminExistente.isEmpty()) {
            usuario adminUser = new usuario();
            adminUser.setNombre("Admin");
            adminUser.setApellido("Sistema");
            adminUser.setCorreo("admin@barbershop.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setTipoUsuario(adminGuardado);
            adminUser.setActivo("S");
            adminUser.setFechaAlta(LocalDateTime.now());
            usuarioRepository.save(adminUser);

            System.out.println("Usuario admin creado: admin@barbershop.com / admin123");
        }
    }

    private void inicializarEstadosServicio() {
        if (estadoServicioRepository.count() > 0) {
            return;
        }

        System.out.println("Inicializando estados de servicio...");

      
        estadoServicio pendiente = new estadoServicio();
        pendiente.setEstadoServicio("PENDIENTE");
        pendiente.setActivo("S");
        pendiente.setFechaAlta(LocalDateTime.now());
        estadoServicioRepository.save(pendiente);

      
        estadoServicio finalizado = new estadoServicio();
        finalizado.setEstadoServicio("FINALIZADO");
        finalizado.setActivo("S");
        finalizado.setFechaAlta(LocalDateTime.now());
        estadoServicioRepository.save(finalizado);

 
        estadoServicio rechazado = new estadoServicio();
        rechazado.setEstadoServicio("RECHAZADO");
        rechazado.setActivo("S");
        rechazado.setFechaAlta(LocalDateTime.now());
        estadoServicioRepository.save(rechazado);

        System.out.println("Estados de servicio creados (PENDIENTE, FINALIZADO, RECHAZADO).");
    }
}