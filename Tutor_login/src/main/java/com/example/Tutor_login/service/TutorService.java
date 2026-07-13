package com.example.Tutor_login.service;

import com.example.Tutor_login.entity.Tutor;
import com.example.Tutor_login.repository.TutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TutorService {

    @Autowired
    private TutorRepository tutorRepository;

    // Register a new tutor
   // Register a new tutor
    public Tutor registerTutor(Tutor tutor) {

        if (tutorRepository.existsByEmail(tutor.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        return tutorRepository.save(tutor);
    }

    // Login
    public Tutor loginTutor(String email, String password) {
        Optional<Tutor> tutor = tutorRepository.findByEmail(email);

        if (tutor.isPresent() && tutor.get().getPassword().equals(password)) {
            return tutor.get();
        }

        return null;
    }

    // Get tutor by ID
    public Tutor getTutorById(Long id) {
        return tutorRepository.findById(id).orElse(null);
    }

    // Get all tutors
    public List<Tutor> getAllTutors() {
        return tutorRepository.findAll();
    }

    // Update tutor
    public Tutor updateTutor(Tutor tutor) {
        return tutorRepository.save(tutor);
    }

    // Delete tutor
    public void deleteTutor(Long id) {
        tutorRepository.deleteById(id);
    }
}