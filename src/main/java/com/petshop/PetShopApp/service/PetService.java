package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.Service;
import com.petshop.PetShopApp.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service // Tam yolunu yazarak karışıklığı önleyelim
@RequiredArgsConstructor
public class PetService {

    private final ServiceRepository serviceRepository;

    public List<Service> findAllServices() {
        return serviceRepository.findAll();
    }
    public Service saveService(Service service) {
        return serviceRepository.save(service);
    }

    public Optional<Service> findById(Long id) {
        return serviceRepository.findById(id);
    }

    public void deleteById(Long id) {
        serviceRepository.deleteById(id);
    }
}