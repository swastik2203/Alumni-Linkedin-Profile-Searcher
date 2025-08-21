package com.linkedin.profilesearcher.service;

import com.linkedin.profilesearcher.entity.Alumni;
import com.linkedin.profilesearcher.repository.AlumniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlumniService {

    private final AlumniRepository alumniRepository;
    private final PhantomBusterService phantomBusterService;

    @Autowired
    public AlumniService(AlumniRepository alumniRepository, PhantomBusterService phantomBusterService) {
        this.alumniRepository = alumniRepository;
        this.phantomBusterService = phantomBusterService;
    }

    public List<Alumni> searchAndSaveAlumni(String university, String designation, Integer passoutYear) {
        List<Alumni> profiles = phantomBusterService.searchLinkedInProfiles(university, designation, passoutYear);
        return alumniRepository.saveAll(profiles);
    }

    public List<Alumni> getAllAlumni() {
        return alumniRepository.findAll();
    }
}