package com.shruti.bfhlapi.service.impl;

import com.shruti.bfhlapi.dto.BfhlRequest;
import com.shruti.bfhlapi.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
    }

    @Test
    void testProcessBfhlData_validInput() {
        // Given
        List<String> inputData = Arrays.asList("a", "1", "334", "4", "R", "$");
        BfhlRequest request = new BfhlRequest(inputData);

        // When
        BfhlResponse response = bfhlService.processBfhlData(request);

        // Then
        assertTrue(response.isSuccess());
        assertEquals("shruti_keshwal_20032006", response.getUserId());
        assertEquals("shrutikeshwal230982@acropolis.in", response.getEmail());
        assertEquals("0827CS231251", response.getRollNumber());
        
        assertEquals(Arrays.asList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        
        // alphabets: A, R -> joined: AR -> reversed: RA -> alternating cap: Ra
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void testProcessBfhlData_exampleFromRequirements() {
        // Given
        // "concat_string Logic: A, ABCD, DOE -> AABCDDOE -> EODDDCBAA -> EoDdCbAa"
        List<String> inputData = Arrays.asList("A", "ABCD", "DOE");
        BfhlRequest request = new BfhlRequest(inputData);

        // When
        BfhlResponse response = bfhlService.processBfhlData(request);

        // Then
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertEquals("EoDdCbAa", response.getConcatString());
    }
    
    @Test
    void testProcessBfhlData_emptyData() {
        // Given
        BfhlRequest request = new BfhlRequest(Arrays.asList());

        // When
        BfhlResponse response = bfhlService.processBfhlData(request);

        // Then
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }
}
