public class Main {
    public static void main(String[] args){
        String petName = "Olivia";
        double petWeightKg = 19.5;
        VaccinationStatus vaccinationStatus = VaccinationStatus.UNKNOWN;
        Pet newPet = new Pet(petName, petWeightKg, vaccinationStatus);

        try{
            newPet.updateWeight(-5.0);
        }catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        System.out.println(newPet.getName());
        System.out.println(newPet.getWeightKg());
        System.out.println(newPet.getVaccinationStatus());
    }

}
