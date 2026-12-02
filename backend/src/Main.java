import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String petName = "Olivia";
        double petWeightKg = 19.5;
        VaccinationStatus vaccinationStatus = VaccinationStatus.UNKNOWN;
        Pet olivia = new Pet(petName, petWeightKg, vaccinationStatus);
        Pet gilberto = new Pet("Gilberto", 7.0, VaccinationStatus.UNKNOWN);

        List<Pet> pets = new ArrayList<>();
        pets.add(olivia);
        pets.add(gilberto);

        try {
            olivia.updateWeight(25.00);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        try{
            List<Pet> matchingPets = findByVaccinationStatus(null, VaccinationStatus.UNKNOWN);
            if (matchingPets.isEmpty()) {
                System.out.println("No pets match the requested vaccination status");
            } else {
                for (Pet pet : matchingPets) {
                    System.out.println(pet.getName());
                }
            }
        }catch(IllegalArgumentException exception){
            System.out.println(exception.getMessage());
        }


    }

    private static List<Pet> findByVaccinationStatus(List<Pet> pets, VaccinationStatus status) {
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
