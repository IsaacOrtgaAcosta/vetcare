package io.github.isaacortgaacosta.vetcare;

public class Pet {
    private String name;
    private double weightKg;
    private VaccinationStatus vaccinationStatus;

    public Pet(String name, double weightKg, VaccinationStatus vaccinationStatus) {
        validateName(name);
        validateWeight(weightKg);
        validateVaccinationStatus(vaccinationStatus);

        this.name = name;
        this.weightKg = weightKg;
        this.vaccinationStatus = vaccinationStatus;
    }

    //Validations

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank");
        }
    }

    private static void validateWeight(double weightKg) {
        if (weightKg <= 0 || !Double.isFinite(weightKg)) {
            throw new IllegalArgumentException("Weight must be positive and finite");
        }
    }

    private static void validateVaccinationStatus(VaccinationStatus vaccinationStatus) {
        if (vaccinationStatus == null) {
            throw new IllegalArgumentException("Vaccination status must not be null");
        }
    }

    //Getters
    public String getName() {
        return name;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public VaccinationStatus getVaccinationStatus() {
        return vaccinationStatus;
    }

    //Setters
    public void rename(String name) {
        validateName(name);
        this.name = name;
    }

    public void updateWeight(double weightKg) {
        validateWeight(weightKg);
        this.weightKg = weightKg;
    }

    public void updateVaccinationStatus(VaccinationStatus vaccinationStatus) {
        validateVaccinationStatus(vaccinationStatus);
        this.vaccinationStatus = vaccinationStatus;
    }
}
