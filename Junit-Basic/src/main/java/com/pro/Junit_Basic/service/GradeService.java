package com.pro.Junit_Basic.service;

import org.springframework.stereotype.Service;

@Service
public class GradeService {

    public String calculateGrade(int marks){
        if(marks <0 || marks >100)
            throw new IllegalArgumentException("Invalid marks");


        if(marks >= 90) return "A";
        if(marks >= 80) return "B";
        if(marks >= 70) return "C";
        if(marks >= 60) return "D";
        return "F";
    }
}
