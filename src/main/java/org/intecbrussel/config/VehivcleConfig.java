package org.intecbrussel.config;

import org.intecbrussel.model.Vehicle;
import org.intecbrussel.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

public class VehivcleConfig {
    @Bean
    CommandLineRunner commandLineRunner(VehicleRepository repository) {
        return args -> {
            Vehicle v1 = new Vehicle();
            v1.setBrand("Volkswagen");
            v1.setModel("Golf");
            v1.setLicensePlate("1-ABC-123");
            v1.setYear(2018);

            Vehicle v2 = new Vehicle();
            v2.setBrand("Tesla");
            v2.setModel("Model 3");
            v2.setLicensePlate("1-ABC-124");
            v2.setYear(2018);

            repository.save(v1);
            repository.save(v2);
        };
    }
}
