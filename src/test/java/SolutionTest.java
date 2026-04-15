import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * SIMULADOR DE HACKERRANK (Versión JUnit 5)
 * Ejecuta con: mvn test
 */
class SolutionTest {

    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private ByteArrayOutputStream testOut;

    @BeforeEach
    void setUpOutput() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    void restoreSystemInputOutput() {
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    private void runTest(String input, String expectedOutput) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Solution.main(new String[0]);
        String actualOutput = testOut.toString().trim().replace("\r\n", "\n");
        assertEquals(expectedOutput.trim().replace("\r\n", "\n"), actualOutput, "El output no coincide.");
    }

    // ==========================================================
    // >>> ÁREA DE MODIFICACIÓN: AÑADE TUS TEST CASES AQUÍ <<<
    // Puedes copiar y pegar estos métodos para crear más tests.
    // ==========================================================

    @Test
    @DisplayName("Test Case 0")
    void testCase0() {
        // Formato: [N elementos] [E1] [E2] ...
        runTest("2 2 3", "5");
    }

    @Test
    @DisplayName("Test Case 1")
    void testCase1() {
        runTest("2 10 20", "30");
    }

    @Test
    @DisplayName("Test Case 2")
    void testCase2() {
        runTest("5 1 2 3 4 5", "15");
    }

    @Test
    @DisplayName("Test Case 3")
    void testCase3() {
        runTest("3 100 200 500", "800");
    }
}
