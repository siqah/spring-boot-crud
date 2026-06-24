package com.amigoscode.springboot;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getAllEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public SoftwareEngineer getEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Software engineer with id [%s] not found".formatted(id)
                ));
    }

    public void addEngineer(SoftwareEngineer request) {
        SoftwareEngineer softwareEngineer = new SoftwareEngineer(
                request.getName(),
                request.getTechStack()
        );
        softwareEngineerRepository.save(softwareEngineer);
    }

    public void deleteEngineerById(Integer id) {
        if (!softwareEngineerRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Software engineer with id [%s] not found".formatted(id)
            );
        }
        softwareEngineerRepository.deleteById(id);
    }

    public void updateEngineer(Integer id, SoftwareEngineer request) {
        SoftwareEngineer softwareEngineer = getEngineerById(id);
        boolean changes = false;

        if (request.getName() != null && !request.getName().isBlank() && !request.getName().equals(softwareEngineer.getName())) {
            softwareEngineer.setName(request.getName());
            changes = true;
        }

        if (request.getTechStack() != null && !request.getTechStack().isBlank() && !request.getTechStack().equals(softwareEngineer.getTechStack())) {
            softwareEngineer.setTechStack(request.getTechStack());
            changes = true;
        }

        if (!changes) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No data changes found");
        }

        softwareEngineerRepository.save(softwareEngineer);
    }
}
