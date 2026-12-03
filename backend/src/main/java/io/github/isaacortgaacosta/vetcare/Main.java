package io.github.isaacortgaacosta.vetcare;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String petName = "Olivia";
        double petWeightKg = 19.5;
        VaccinationStatus vaccinationStatus = VaccinationStatus.OVERDUE;
        Pet olivia = new Pet(petName, petWeightKg, vaccinationStatus);
        Pet gilberto = new Pet("Gilberto", 7.0, VaccinationStatus.UNKNOWN);

        List<Pet> pets = new ArrayList<>();
        pets.add(olivia);
        pets.add(gilberto);

        PetService petService = new PetService();

        try {
            List<Pet> matchingPets = petService.findByVaccinationStatus(pets, VaccinationStatus.UP_TO_DATE);
            if (matchingPets.isEmpty()) {
                System.out.println("No pets match the requested vaccination status");
            } else {
                for (Pet pet : matchingPets) {
                    System.out.println(pet.getName());
                }
            }
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }


}
