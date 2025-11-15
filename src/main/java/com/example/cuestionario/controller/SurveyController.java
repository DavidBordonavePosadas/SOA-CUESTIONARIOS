package com.example.cuestionario.controller;

import com.example.cuestionario.model.Survey;
import com.example.cuestionario.repository.SurveyRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/surveys")
public class SurveyController {

    @Autowired
    private SurveyRepository surveyRepository;

    @GetMapping
    public List<Survey> getAllSurveys() {
        return surveyRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Survey> getSurveyById(@PathVariable(value = "id") Long surveyId) {
        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new RuntimeException("Survey not found with id: " + surveyId));
        return ResponseEntity.ok().body(survey);
    }

    @PostMapping
    public Survey createSurvey(@Valid @RequestBody Survey survey) {
        return surveyRepository.save(survey);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Survey> updateSurvey(@PathVariable(value = "id") Long surveyId,
                                           @Valid @RequestBody Survey surveyDetails) {
        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new RuntimeException("Survey not found with id: " + surveyId));

        survey.setTitulo(surveyDetails.getTitulo());
        survey.setDescripcion(surveyDetails.getDescripcion());
        survey.setEstatus(surveyDetails.getEstatus());

        final Survey updatedSurvey = surveyRepository.save(survey);
        return ResponseEntity.ok(updatedSurvey);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSurvey(@PathVariable(value = "id") Long surveyId) {
        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new RuntimeException("Survey not found with id: " + surveyId));

        surveyRepository.delete(survey);
        return ResponseEntity.ok().build();
    }
}
