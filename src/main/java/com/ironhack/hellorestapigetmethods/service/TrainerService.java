package com.ironhack.hellorestapigetmethods.service;

import com.ironhack.hellorestapigetmethods.model.Trainer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TrainerService {

    private final ArrayList<Trainer> trainers = new ArrayList<>();

    public TrainerService() {
        trainers.add(new Trainer(1, "Ash", "Kanto", 8));
        trainers.add(new Trainer(2, "Misty", "Kanto", 6));
        trainers.add(new Trainer(3, "Brock", "Kanto", 3));
        trainers.add(new Trainer(4, "Cythia", "Sinnoh", 9));
    }

    public ArrayList<Trainer> getAll() {
        return trainers;
    }

    public Trainer getByIndex(int index) {
        // it would be good to add validations of index
        return trainers.get(index);
    }

    public ArrayList<Trainer> searchByNameContaining(String keyword) {
        ArrayList<Trainer> result = new ArrayList<>(); // <- to fill it and return it

        boolean isKeywordNull = keyword == null;
        boolean isKeywordEmptyString = keyword == "";

        if (isKeywordNull) {
            return result;
        }

        if (isKeywordEmptyString) {
            return getAll();
        }

        for (Trainer trainer : trainers) {
            boolean isNamePresent = trainer.getName() != null;
            String nameToLowerCase = trainer.getName().toLowerCase();
            String keywordLowerCase = keyword.toLowerCase();
            boolean containsKeyword = nameToLowerCase.contains(keywordLowerCase);

            if (isNamePresent && containsKeyword) {
                result.add(trainer);
            }
        }

        return result;
    }

    public ArrayList<Trainer> filterByMinBadgesAndNames(int minBadges, ArrayList<String> names) {
        ArrayList<Trainer> result = new ArrayList<>();

        for (Trainer trainer : trainers) {
            // !names.isEmpty() --> names.size > 0
            // !true = false

            boolean okBadges = trainer.getBadges() >= minBadges;
            boolean okNameList = false; // <- first false as I didn't check my names arrayList yet


            boolean areNamesNotNullAndNotEmpty = names != null && !names.isEmpty();
            boolean areNamesNullOrEmpty = names == null || names.isEmpty();

            if (areNamesNotNullAndNotEmpty) {

                for (String nameFromArrayList : names) {
                    boolean isNamePresent = trainer.getName() != null;

                    if (isNamePresent && nameFromArrayList.equalsIgnoreCase(trainer.getName())) {
                        okNameList = true;
                        break; // <-- stop the names loop
                    }
                }
            }

            // this trainer is added if the badges are okay and the trainer's name is inside the list
            // OR
            // this trainer is added if the badges are okay and I'm not looking for trainer names
            if ((okBadges && okNameList) || (okBadges && areNamesNullOrEmpty)) {
                result.add(trainer);
            }

        }
        return result;
    }

    public boolean existsByName(String name) {
        boolean result = false;
        if (name == null) {
            return false;
        }

        for (Trainer trainer : trainers) {
            if (trainer.getName().equalsIgnoreCase(name)) {
                result = true;
                break;
            }
        }

        return result;
    }
}
