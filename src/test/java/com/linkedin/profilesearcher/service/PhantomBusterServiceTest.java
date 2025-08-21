package com.linkedin.profilesearcher.service;

import com.linkedin.profilesearcher.entity.Alumni;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PhantomBusterServiceTest {

    private final PhantomBusterService phantomBusterService = new PhantomBusterService();

    @Test
    void searchLinkedInProfiles_ShouldReturnMockData() {
        List<Alumni> result = phantomBusterService.searchLinkedInProfiles("MIT", "Software Engineer", 2020);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("MIT", result.get(0).getUniversity());
        assertEquals("Software Engineer", result.get(0).getCurrentRole());
    }

    @Test
    void searchLinkedInProfiles_WithNullYear_ShouldReturnMockData() {
        List<Alumni> result = phantomBusterService.searchLinkedInProfiles("Stanford", "Data Scientist", null);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Stanford", result.get(0).getUniversity());
        assertEquals("Data Scientist", result.get(0).getCurrentRole());
    }
}