package com.webclient.ejercicio7.config;

import com.webclient.ejercicio7.model.Entrenador;
import com.webclient.ejercicio7.model.Vehiculo;
import com.webclient.ejercicio7.repository.EntrenadorRepository;
import com.webclient.ejercicio7.repository.VehiculoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner initDatabase(EntrenadorRepository entrenadorRepository, VehiculoRepository vehiculoRepository) {
        return args -> {
            if (entrenadorRepository.count() == 0) {
                entrenadorRepository.saveAll(List.of(
                        new Entrenador("Diego Ramírez", "Fútbol", 7, "diego.ramirez@clubsport.com"),
                        new Entrenador("Sofía Martínez", "Natación", 6, "sofia.martinez@clubsport.com"),
                        new Entrenador("Miguel Torres", "Crossfit y Funcional", 9, "miguel.torres@clubsport.com"),
                        new Entrenador("Valeria Castro", "Yoga y Pilates", 5, "valeria.castro@clubsport.com")
                ));
            }

            if (vehiculoRepository.count() == 0) {
                vehiculoRepository.saveAll(List.of(
                        new Vehiculo("Toyota", "RAV4", 2023, "Blanco Perla", new BigDecimal("31200.00")),
                        new Vehiculo("Mazda", "3 Sedán", 2024, "Rojo Brillante", new BigDecimal("25900.00")),
                        new Vehiculo("Honda", "CR-V", 2022, "Gris Metálico", new BigDecimal("33400.00")),
                        new Vehiculo("Volkswagen", "Jetta", 2023, "Azul Marino", new BigDecimal("24800.00")),
                        new Vehiculo("Hyundai", "Tucson", 2024, "Negro", new BigDecimal("29500.00"))
                ));
            }
        };
    }
}
