package com.xworkz.bubbleapp.service;

import com.xworkz.bubbleapp.dto.SurveyServletDto;
import com.xworkz.bubbleapp.impl.SurveyServletService;

public class SurveyServletImpl implements SurveyServletService {
    @Override
    public void validateAndSave(SurveyServletDto surveyServletDto) {
        System.out.println("running validateAndSave in SurveyServletImpl ");
        System.out.println("SurveyServletDto in Service :"+surveyServletDto);

        // Validation

        if(surveyServletDto !=null){
            String name = surveyServletDto.toString();
            String occupation = surveyServletDto.toString();
            boolean inValid = false;


        }

    }
}
