package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.service.CandidateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

public class GameController {

    @RestController
    @RequestMapping("/api/candidates")
    @CrossOrigin(origins = "*")
    public class CandidateController {

        private final CandidateService candidateService;

        public CandidateController(CandidateService candidateService) {
            this.candidateService = candidateService;
        }

        @GetMapping
        public ResponseEntity<List<Candidate>> getAllCandidates() {
            List<Candidate> candidates = candidateService.getAllCandidates();
            return ResponseEntity.ok(candidates);
}
