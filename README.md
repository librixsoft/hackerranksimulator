# HackerRank Local Simulator (Java + Maven)

This infrastructure is designed to **simulate HackerRank challenges locally with AI support** before submitting them to the platform. It allows you to rapidly validate your logic, debug errors, and ensure all test cases pass before making the official submission.

**Author:** Anibal Gomez

---

## File Structure
- `src/main/java/Solution.java`: Your main code goes here (the part you will copy to HackerRank).
- `src/test/java/SolutionTest.java`: The test engine with individual Test Cases.
- `pom.xml`: Maven configuration for managing JUnit 5 dependencies.

## How to Add Test Cases (Copy & Paste)
Open `src/test/java/SolutionTest.java`. You will see code blocks marked as `testCaseX()`.

For each HackerRank test case:
1. Copy an existing method (e.g., `testCase1`).
2. Paste the **Input** and expected **Output** into the corresponding variables within the method.

```java
@Test
@DisplayName("Test Case 4")
void testCase4() {
    String input = "Paste input here";
    String output = "Paste expected output here";
    runTest(input, output);
}
```

## Running Tests
From your terminal, in the project root directory, use Maven commands:

### Run all cases:
```bash
mvn test
```

### Run a specific case (e.g., Case 1):
```bash
mvn test -Dtest=SolutionTest#testCase1
```

---

## Requirements
- Java 11 or higher.
- Maven installed (`mvn -v` to check).
- An IDE like VS Code or IntelliJ for a better experience.

Good luck with your challenges!
