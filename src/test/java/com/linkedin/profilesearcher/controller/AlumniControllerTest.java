package com.linkedin.profilesearcher.controller;

import com.linkedin.profilesearcher.dto.ApiResponse;
import com.linkedin.profilesearcher.dto.SearchRequest;
import com.linkedin.profilesearcher.entity.Alumni;
import com.linkedin.profilesearcher.service.AlumniService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class AlumniControllerTest {

    @Autowired
    private AlumniController alumniController;

    @MockBean
    private AlumniService alumniService;

    @Test
    void searchAlumni_ShouldReturnSuccessResponse() {
        SearchRequest request = new SearchRequest("MIT", "Software Engineer", 2020);
        List<Alumni> mockAlumni = Arrays.asList(
            new Alumni("John Doe", "Software Engineer", "MIT", "Boston, MA", "Engineer at Tech Corp", 2020)
        );

        when(alumniService.searchAndSaveAlumni(anyString(), anyString(), anyInt()))
            .thenReturn(mockAlumni);

        ResponseEntity<ApiResponse<Alumni>> response = alumniController.searchAlumni(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("success", response.getBody().getStatus());
        assertEquals("John Doe", response.getBody().getData().get(0).getName());
    }

    @Test
    void getAllAlumni_ShouldReturnAllAlumni() {
        List<Alumni> mockAlumni = Arrays.asList(
            new Alumni("John Doe", "Software Engineer", "MIT", "Boston, MA", "Engineer at Tech Corp", 2020),
            new Alumni("Jane Smith", "Data Scientist", "MIT", "San Francisco, CA", "Data Scientist | AI Expert", 2019)
        );

        when(alumniService.getAllAlumni()).thenReturn(mockAlumni);

        ResponseEntity<ApiResponse<Alumni>> response = alumniController.getAllAlumni();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("success", response.getBody().getStatus());
        assertEquals(2, response.getBody().getData().size());
    }
}