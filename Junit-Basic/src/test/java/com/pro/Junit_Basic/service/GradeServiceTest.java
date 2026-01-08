package com.pro.Junit_Basic.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GradeServiceTest {

    private GradeService gradeService = new GradeService();

    @ParameterizedTest
    @CsvSource({
            "95, A",
            "85, B",
            "75, C",
            "65, D",
            "55, F",
            "90, A",
            "89, B"
    })
    @DisplayName("Should calculate correct grade for marks")
    void testCalculateGrade(int marks,String expectedGrade){
        String actualGrade = gradeService.calculateGrade(marks);
        assertEquals(expectedGrade,actualGrade);
    }

    @ParameterizedTest
    @ValueSource(ints = {-10,101,200,-1})
    @DisplayName("Should throw exception for invalid marks")
    void testInvalidMarks(int invalidMarks){
        assertThrows(IllegalArgumentException.class,
                ()->gradeService.calculateGrade(invalidMarks));
    }
}
