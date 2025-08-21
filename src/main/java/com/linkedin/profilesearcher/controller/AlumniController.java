package com.linkedin.profilesearcher.controller;

import com.linkedin.profilesearcher.dto.ApiResponse;
import com.linkedin.profilesearcher.dto.SearchRequest;
import com.linkedin.profilesearcher.entity.Alumni;
import com.linkedin.profilesearcher.service.AlumniService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumni")
public class AlumniController {

    private final AlumniService alumniService;

    @Autowired
    public AlumniController(AlumniService alumniService) {
        this.alumniService = alumniService;
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Alumni>> searchAlumni(@Valid @RequestBody SearchRequest request) {
        try {
            List<Alumni> alumni = alumniService.searchAndSaveAlumni(
                request.getUniversity(), 
                request.getDesignation(), 
                request.getPassoutYear()
            );
            return ResponseEntity.ok(ApiResponse.success(alumni));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to search alumni: " + e.getMessage()));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Alumni>> getAllAlumni() {
        try {
            List<Alumni> alumni = alumniService.getAllAlumni();
            return ResponseEntity.ok(ApiResponse.success(alumni));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to retrieve alumni: " + e.getMessage()));
        }
    }
}