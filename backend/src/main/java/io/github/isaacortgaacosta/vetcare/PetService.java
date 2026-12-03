package io.github.isaacortgaacosta.vetcare;

import java.util.ArrayList;
import java.util.List;

public class PetService {
    public List<Pet> findByVaccinationStatus(List<Pet> pets, VaccinationStatus status) {
        if (pets == null || status == null) {
            throw new IllegalArgumentException("Pets or status can't be null");
        }

        List<Pet> matchingPets = new ArrayList<>();

        for (Pet pet : pets) {
            if (pet.getVaccinationStatus() == status) {
                matchingPets.add(pet);
            }
        }
        return matchingPets;
    }
}
