package com.alumini.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.alumini.system.model.Alumini;
import com.alumini.system.service.AluminiService;

import java.util.List;

@RestController  // ✅ use RestController (not Controller) to return JSON
@RequestMapping("/alumini")
@CrossOrigin(origins = "*") // ✅ allow frontend JS access
public class AluminiController {

    @Autowired
    private AluminiService alumniService;

    // ✅ Fetch all alumni (GET)
    @GetMapping("/list")
    public List<Alumini> getAllAlumni() {
        return alumniService.getAllAlumni();
    }

    // ✅ Add new alumni (POST)
    @PostMapping("/add")
    public Alumini addAlumni(@RequestBody Alumini alumni) {
        return alumniService.addAlumini(alumni);
    }

    // ✅ Delete alumni by ID (DELETE)
    @DeleteMapping("/{id}")
    public String deleteAlumni(@PathVariable Long id) {
        alumniService.deleteAlumni(id);
        return "Deleted successfully";
    }
}