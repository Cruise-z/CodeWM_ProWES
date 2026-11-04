/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game starts without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions. It's a smoke test for runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main() here because it would start the GUI.
      // Instead, we verify the class can be instantiated and dependencies are correct.
    });
  }

  /**
   * Tests one small core rule: snake movement updates position correctly.
   * This test isolates the Snake entity behavior to ensure core logic works.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at the default starting position
    Snake snake = new Snake();
    
    // Store the initial head position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // After moving right (default direction), head x should increase
    // and y should remain the same
    assertEquals(initialHeadX + 25, snake.getHeadX());
    assertEquals(initialHeadY, snake.getHeadY());
    
    // Change direction to up
    snake.setDirection(Direction.UP);
    snake.move();
    
    // After moving up, head x should remain the same
    // and y should decrease
    assertEquals(initialHeadX + 25, snake.getHeadX());
    assertEquals(initialHeadY - 25, snake.getHeadY());
  }

  /**
   * Tests food generation logic to ensure it produces valid positions.
   * This test ensures core rule behavior for food management.
   */
  @Test
  public void testFoodGeneration() {
    // Create a food instance
    Food food = new Food();
    
    // Generate food at least once to set its position
    food.generate(null);
    
    // Get the food position
    int foodX = food.getPosition().x;
    int foodY = food.getPosition().y;
    
    // Validate that the position is within valid bounds
    assertTrue(foodX >= 0);
    assertTrue(foodY >= 0);
    assertTrue(foodX < 600);  // BOARD_WIDTH
    assertTrue(foodY < 600);  // BOARD_HEIGHT
    
    // Validate that the position is aligned to UNIT_SIZE grid
    assertEquals(0, foodX % 25);
    assertEquals(0, foodY % 25);
  }

  /**
   * Tests map collision detection with a snake at boundary.
   * This test ensures core rule behavior for collision detection.
   */
  @Test
  public void testMapBoundaryCollision() {
    // Create a map
    Map map = new Map();
    
    // Create a snake positioned at the boundary
    Snake snake = new Snake();
    
    // Move snake to the left boundary
    snake.setDirection(Direction.LEFT);
    // Move beyond left boundary
    snake.move();  // This should put snake outside left boundary
    snake.move();  // This should put snake outside left boundary
    
    // Check if collision is detected
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests scoring mechanism to ensure points increase correctly.
   * This test ensures core rule behavior for scoring.
   */
  @Test
  public void testScoreIncrease() {
    // Create a score instance
    Score score = new Score();
    
    // Initial score should be zero
    assertEquals(0, score.getPoints());
    
    // Increase the score
    score.increase();
    
    // Score should now be 1
    assertEquals(1, score.getPoints());
    
    // Increase again
    score.increase();
    
    // Score should now be 2
    assertEquals(2, score.getPoints());
  }
}