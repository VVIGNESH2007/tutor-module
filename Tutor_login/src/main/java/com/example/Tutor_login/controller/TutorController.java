package com.example.Tutor_login.controller;

import com.example.Tutor_login.dto.TutorLoginRequest;
import com.example.Tutor_login.dto.TutorSignupRequest;
import com.example.Tutor_login.entity.Tutor;
import com.example.Tutor_login.service.TutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutors")
@CrossOrigin("*")
public class TutorController {

    @Autowired
    private TutorService tutorService;

    // Register Tutor
    @PostMapping("/signup")
    public Tutor registerTutor(@RequestBody TutorSignupRequest request) {

        Tutor tutor = new Tutor();

        tutor.setFullName(request.getFullName());
        tutor.setEmail(request.getEmail());
        tutor.setPassword(request.getPassword());
        tutor.setExpertise(request.getExpertise());
        tutor.setExperience(request.getExperience());
        tutor.setBio(request.getBio());
        tutor.setAvailability(request.getAvailability());

        return tutorService.registerTutor(tutor);
    }

    // Login Tutor
    @PostMapping("/login")
    public Tutor loginTutor(@RequestBody TutorLoginRequest request) {

        return tutorService.loginTutor(
                request.getEmail(),
                request.getPassword()
        );
    }

    // Get Tutor by ID
    @GetMapping("/{id}")
    public Tutor getTutorById(@PathVariable Long id) {
        return tutorService.getTutorById(id);
    }

    // Get All Tutors
    @GetMapping("/all")
    public List<Tutor> getAllTutors() {
        return tutorService.getAllTutors();
    }

    // Update Tutor
    @PutMapping("/update")
    public Tutor updateTutor(@RequestBody Tutor tutor) {
        return tutorService.updateTutor(tutor);
    }

    // Delete Tutor
    @DeleteMapping("/{id}")
    public String deleteTutor(@PathVariable Long id) {
        tutorService.deleteTutor(id);
        return "Tutor deleted successfully!";
    }
}