package by.iba.diploma_101_back.controller;

import by.iba.diploma_101_back.model.Specialization;
import by.iba.diploma_101_back.repository.SpecializationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api")
public class SpecializationController {
    private final SpecializationRepository specializationRepository;

    @GetMapping("/specializations")
    public List<Specialization> getAllSpecializations() {
        return specializationRepository.findAll();
    }
}
