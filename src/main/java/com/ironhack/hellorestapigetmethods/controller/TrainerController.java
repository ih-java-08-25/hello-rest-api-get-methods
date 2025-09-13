package com.ironhack.hellorestapigetmethods.controller;

import com.ironhack.hellorestapigetmethods.model.Trainer;
import com.ironhack.hellorestapigetmethods.service.TrainerService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/trainers") // this sets the begging of all the URLs of this class to start with /trainer
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    // HTTP GET Method
    // http://localhost:8080/trainers --> full address or endpoint or URL
    @GetMapping()
    public ArrayList<Trainer> getAll() {
        return trainerService.getAll();
    }

    // http://localhost:8080/trainers/{index}
    // {pathVariable}
    @GetMapping("/{index}")
    public Trainer getByIndex(@PathVariable(name = "index") int i) {
        return trainerService.getByIndex(i);
    }

    // http://localhost:8080/trainers/search <-- name will be = "", the defaultValue
    // http://localhost:8080/trainers/search?name=ash
    // REQUEST PARAMS: first one with ?requestParamName=requestParamValue
    @GetMapping("/search")
    public ArrayList<Trainer> search(@RequestParam(name = "name", required = false, defaultValue = "") String name) {
        return trainerService.searchByNameContaining(name);
    }

    // http://localhost:8080/trainers/filter
    // http://localhost:8080/trainers/filter?minBadges=1
    // http://localhost:8080/trainers/filter?names=Ash,Misty
    // http://localhost:8080/trainers/filter?names=Ash,Misty&minBadges=1

    @GetMapping("/filter")
    public ArrayList<Trainer> filter(@RequestParam(name = "badges", required = false, defaultValue = "0") int minBadges,
                                     @RequestParam(required = false) ArrayList<String> names) {
        return trainerService.filterByMinBadgesAndNames(minBadges, names);
    }

    // http://localhost:8080/trainers/exists
    // http://localhost:8080/trainers/exists?keyword=Ash

    @GetMapping("/exists")
    public boolean exists(@RequestParam(name = "keyword") String name) { // mandatory request param
        return trainerService.existsByName(name);
    }

    // http://localhost:8080/trainers/exists
    // http://localhost:8080/trainers/exists?keyword=Ash

    @GetMapping("/exists-prettier")
    public String existsWithReturnString(@RequestParam(name = "keyword") String name) { // mandatory request param
        boolean exists = trainerService.existsByName(name);

        if (exists) {
            return "✅ Trainer '" + name + "' exists!";
        } else {
            return "❌ Trainer '" + name + "' not found.";
        }
    }
}
