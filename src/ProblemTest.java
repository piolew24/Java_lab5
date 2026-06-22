import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProblemTest {

  @Test
  void testAtLeastOneItemWhenPossible() {
    Problem problem = new Problem(3, 42, 2, 5);
    Result result = problem.Solve(5);

    assertFalse(result.getItemNumbers().isEmpty());

    assertEquals(result.getItemNumbers().size(), result.getQuantities().size());
    assertTrue(result.getTotalWeight() > 0);
    assertTrue(result.getTotalValue() > 0);
  }

  @Test
  void testNoItemWhenCapacityTooSmall() {
    Problem problem = new Problem(2, 100, 10, 15);
    Result result = problem.Solve(5);

    assertTrue(result.getItemNumbers().isEmpty());
    assertEquals(0, result.getTotalValue());
    assertEquals(0, result.getTotalWeight());
  }

  @Test
  void testWeightsAndValuesInRange() {
    int lowerBound = 3;
    int upperBound = 8;
    Problem problem = new Problem(5, 123, lowerBound, upperBound);

    for (Integer weight : problem.getWeights()) {
      assertTrue(weight >= lowerBound && weight <= upperBound);
    }

    for (Integer value : problem.getValues()) {
      assertTrue(value >= lowerBound && value <= upperBound);
    }
  }

  @Test
  void testResultCorrectnessForSpecificInstance() {
    Problem problem = new Problem(3, 99, 1, 4);
    Result result = problem.Solve(25);

    int calculatedWeight = 0;
    int calculatedValue = 0;

    for (int i = 0; i < result.getItemNumbers().size(); i++) {
      calculatedWeight += result.getItemWeights().get(i) * result.getQuantities().get(i);
      calculatedValue += result.getItemValues().get(i) * result.getQuantities().get(i);
    }

    assertEquals(calculatedWeight, result.getTotalWeight());
    assertEquals(calculatedValue, result.getTotalValue());
    assertTrue(result.getTotalWeight() <= result.getCapacity());
  }
}