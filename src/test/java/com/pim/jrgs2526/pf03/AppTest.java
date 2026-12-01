package com.pim.jrgs2526.pf03;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @ParameterizedTest
    @CsvSource({
            "6, 1",
            "2, -1"
    })
    public void testCalculateGrade(int mark, int expected) {
        App main = new App();
        int result = main.calcularNota(mark);
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @ValueSource(ints = {63})
    public void testCalculateGradeError(int invalidMark) {
        App main = new App();
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> main.calcularNota(invalidMark));
        Assertions.assertEquals("Error al calcular nota", e.getMessage());
    }
}
