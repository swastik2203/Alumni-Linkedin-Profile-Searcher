package com.linkedin.profilesearcher.service;

import com.linkedin.profilesearcher.entity.Alumni;
import com.linkedin.profilesearcher.repository.AlumniRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class AlumniServiceTest {

    @Autowired
    private AlumniService alumniService;

    @MockBean
    private AlumniRepository alumniRepository;

    @Test
    void searchAndSaveAlumni_ShouldReturnSavedAlumni() {
        List<Alumni> mockAlumni = Arrays.asList(
            new Alumni("John Doe", "Software Engineer", "MIT", "Boston, MA", "Engineer at Tech Corp", 2020),
            new Alumni("Jane Smith", "Data Scientist", "MIT", "San Francisco, CA", "Data Scientist | AI Expert", 2019)
        );

        when(alumniRepository.saveAll(anyList())).thenReturn(mockAlumni);

        List<Alumni> result = alumniService.searchAndSaveAlumni("MIT", "Software Engineer", 2020);

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void getAllAlumni_ShouldReturnAllAlumni() {
        List<Alumni> mockAlumni = Arrays.asList(
            new Alumni("John Doe", "Software Engineer", "MIT", "Boston, MA", "Engineer at Tech Corp", 2020)
        );

        when(alumniRepository.findAll()).thenReturn(mockAlumni);

        List<Alumni> result = alumniService.getAllAlumni();

        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getName());
    }
}