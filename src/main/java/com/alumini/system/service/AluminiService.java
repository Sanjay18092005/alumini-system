package com.alumini.system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumini.system.model.Alumini;
import com.alumini.system.repository.AluminiRepository;

import java.util.List;

@Service
public class AluminiService {
    @Autowired
    private AluminiRepository aluminiRepository;

    public List<Alumini> getAllAlumni() {
        return aluminiRepository.findAll();
    }

    public Alumini addAlumini(Alumini alumini) {
        
        return aluminiRepository.save(alumini);
    }

    public Alumini getAlumniById(Long id) {
        return aluminiRepository.findById(id).orElse(null);
    }

    public void deleteAlumni(Long id) {
        aluminiRepository.deleteById(id);
    }
}