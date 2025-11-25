package org.intecbrussel.service;

import org.intecbrussel.model.Vehicle;
import org.intecbrussel.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class VehicleServiceImpl implements VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public List<Vehicle> getAllVehicles(){
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle getVehicleById(Long id){
        return vehicleRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicle saveVehicle(Vehicle vehicle){
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle){
        Optional<Vehicle> optionalVehicle = vehicleRepository.findById(id);
        if(optionalVehicle.isPresent()){
            Vehicle existing = optionalVehicle.get();
            existing.setBrand(vehicle.getBrand());
            existing.setModel(vehicle.getModel());
            existing.setLicensePlate(vehicle.getLicensePlate());
            existing.setYear(vehicle.getYear());
            return vehicleRepository.save(existing);
        }else {
            return null;
        }
    }

    @Override
    public void deleteVehicle(Long id){
        vehicleRepository.deleteById(id);
    }
}
