package io.github.isaacortgaacosta.vetcare;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.EnumSource;

public class PetTest {
    Pet testPet = new Pet("Olivia", 20.0, VaccinationStatus.UNKNOWN);


    //Pet weight
    @ParameterizedTest
    @ValueSource(doubles = {0.0, -10.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidWeightAndPreservesPreviousWeight(double invalidWeight) {
        double testPetWeightBeforeUpdate = testPet.getWeightKg();


        assertThrows(IllegalArgumentException.class, () -> {
            testPet.updateWeight(invalidWeight);
        });

        assertEquals(testPetWeightBeforeUpdate, testPet.getWeightKg());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -10.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void rejectsInvalidWeightOnCreation(double invalidWeight) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pet("Olivia", invalidWeight, VaccinationStatus.OVERDUE);
        });

    }

    @Test
    void updatesWeightWhenValid() {

        testPet.updateWeight(25.00);
        assertEquals(25.00, testPet.getWeightKg());
    }

    //Pet name
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
    void rejectsInvalidNameOnCreation(String invalidName) {

        assertThrows(IllegalArgumentException.class, () -> {
            new Pet(invalidName, 20.50, VaccinationStatus.UNKNOWN);
        });
    }


    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
    void rejectsInvalidNameAndPreservesPreviousName(String invalidName) {
        String petName = testPet.getName();
        assertThrows(IllegalArgumentException.class, () -> {
            testPet.rename(invalidName);
        });
        assertEquals(petName, testPet.getName());
    }

    @Test
    void renamesPetWhenNameIsValid() {
        testPet.rename("Gilberto");
        assertEquals("Gilberto", testPet.getName());
    }

    //Pet vaccinations

    @Test
    void rejectsNullVaccinationStatusOnCreation() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Pet("Florentina", 5, null);
        });
    }

    @Test
    void rejectsNullVaccinationStatusAndPreservesPreviousStatus() {

        assertThrows(IllegalArgumentException.class, () -> {
            testPet.updateVaccinationStatus(null);
        });

        assertEquals(VaccinationStatus.UNKNOWN, testPet.getVaccinationStatus());
    }

    @ParameterizedTest
    @EnumSource(VaccinationStatus.class)
    void updatesVaccinationStatusWhenValid(VaccinationStatus status) {
        VaccinationStatus initialStatus =
                status == VaccinationStatus.UNKNOWN
                        ? VaccinationStatus.UP_TO_DATE
                        : VaccinationStatus.UNKNOWN;
        Pet newPetForValidStatus = new Pet("Tarso", 22.00, initialStatus);
        newPetForValidStatus.updateVaccinationStatus(status);
        assertEquals(status, newPetForValidStatus.getVaccinationStatus());
    }

    @ParameterizedTest
    @EnumSource(VaccinationStatus.class)
    void createsPetWithValidData(VaccinationStatus status) {
        Pet newValidPet = new Pet("Kramer", 20.00, status);
        assertEquals("Kramer", newValidPet.getName());
        assertEquals(20.00, newValidPet.getWeightKg());
        assertEquals(status, newValidPet.getVaccinationStatus());

    }

}
