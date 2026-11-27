
package com.example.convenios.config;

import com.example.convenios.entity.Convenio;
import com.example.convenios.repository.ConvenioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarConvenios(ConvenioRepository repository) {

        return args -> {

            if (repository.count() > 0) {
                return;
            }

            List<Convenio> convenios = List.of(

                    new Convenio(
                            "DENTAL",
                            "Convenio Dental Familiar",
                            "Beneficios y descuentos en servicios odontológicos.",
                            "Descuento sujeto a evaluación y condiciones del prestador.",
                            List.of(
                                    "Clínica Dental Sonrisa",
                                    "Centro Odontológico Familiar"
                            )
                    ),

                    new Convenio(
                            "AUTOMOTRIZ",
                            "Convenio Automotriz",
                            "Beneficios en servicios de mantenimiento vehicular.",
                            "Beneficios sujetos a los servicios contratados.",
                            List.of(
                                    "Servicio Automotriz Central",
                                    "Taller Mecánico Integral"
                            )
                    ),

                    new Convenio(
                            "VETERINARIO",
                            "Convenio Veterinario",
                            "Beneficios en atención y cuidado de mascotas.",
                            "La cobertura depende de los servicios disponibles.",
                            List.of(
                                    "Clínica Veterinaria Animal",
                                    "Centro Veterinario Mascotas"
                            )
                    ),

                    new Convenio(
                            "OTROS",
                            "Convenio General",
                            "Beneficios en servicios de distintos establecimientos.",
                            "Consultar condiciones particulares del prestador.",
                            List.of(
                                    "Servicios Asociados",
                                    "Comercios Adheridos"
                            )
                    )
            );

            repository.saveAll(convenios);

            System.out.println("Convenios iniciales cargados correctamente.");
        };
    }
}
