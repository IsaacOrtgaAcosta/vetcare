package io.github.isaacortgaacosta.vetcare;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PetTest {


    @Test
    void rejectsInvalidWeightAndPreservesPreviousWeight() {
        Pet testPet = new Pet("Olivia", 20.0, VaccinationStatus.UNKNOWN);
        double testPetWeightBeforeUpdate = testPet.getWeightKg();


        assertThrows(IllegalArgumentException.class, () -> {
            testPet.updateWeight(-10.0);
        });

        assertEquals(testPetWeightBeforeUpdate, testPet.getWeightKg());
    }
}
