package com.amigoscode.springboot;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getAllEngineers();
    }

    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable("id") Integer id) {
        return softwareEngineerService.getEngineerById(id);
    }

    @PostMapping
    public void registerSoftwareEngineer(@RequestBody SoftwareEngineer request) {
        softwareEngineerService.addEngineer(request);
    }

    @DeleteMapping("{id}")
    public void deleteSoftwareEngineer(@PathVariable("id") Integer id) {
        softwareEngineerService.deleteEngineerById(id);
    }

    @PutMapping("{id}")
    public void updateSoftwareEngineer(@PathVariable("id") Integer id,
                                       @RequestBody SoftwareEngineer request) {
        softwareEngineerService.updateEngineer(id, request);
    }
}
