package com.flashframe.service;

import com.flashframe.dto.studio.ServiceRequest;
import com.flashframe.dto.studio.ServiceResponse;
import com.flashframe.entity.ServiceEntity;
import com.flashframe.exception.ResourceNotFoundException;
import com.flashframe.repository.ServiceRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServiceCatalogService {

    private final ServiceRepository serviceRepository;

    public List<ServiceResponse> findAll() {
        return serviceRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ServiceResponse create(ServiceRequest request) {
        ServiceEntity service = ServiceEntity.builder()
                .title(request.title().trim())
                .description(request.description().trim())
                .price(request.price())
                .durationMinutes(request.durationMinutes())
                .imageUrl(request.imageUrl().trim())
                .build();

        return toResponse(serviceRepository.save(service));
    }

    public ServiceResponse update(Long id, ServiceRequest request) {
        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));

        service.setTitle(request.title().trim());
        service.setDescription(request.description().trim());
        service.setPrice(request.price());
        service.setDurationMinutes(request.durationMinutes());
        service.setImageUrl(request.imageUrl().trim());

        return toResponse(serviceRepository.save(service));
    }

    public void delete(Long id) {
        if (!serviceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Service not found");
        }
        serviceRepository.deleteById(id);
    }

    public ServiceEntity findEntityById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));
    }

    private ServiceResponse toResponse(ServiceEntity service) {
        return new ServiceResponse(
                service.getId(),
                service.getTitle(),
                service.getDescription(),
                service.getPrice(),
                service.getDurationMinutes(),
                service.getImageUrl()
        );
    }
}
