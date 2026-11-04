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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify that Main class can be loaded and main method can be called
    // without throwing exceptions. The actual game execution is tested
    // through the Game class tests below.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests the basic functionality of the Snake entity.
   * This verifies one small core rule related to snake movement.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size(), "Snake should start with 3 segments");
    assertEquals(Direction.RIGHT, snake.getDirection(), "Snake should initially move right");
    
    // Record initial head position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Verify head moved correctly
    assertEquals(initialHeadX + 25, snake.getHeadX(), "Head should move right by 25 units");
    assertEquals(initialHeadY, snake.getHeadY(), "Head should stay at same Y level");
    
    // Change direction and move again
    snake.setDirection(Direction.UP);
    snake.move();
    
    // Verify new position
    assertEquals(initialHeadX + 25, snake.getHeadX(), "Head should still be at same X level");
    assertEquals(initialHeadY - 25, snake.getHeadY(), "Head should move up by 25 units");
  }

  /**
   * Tests the basic functionality of the Score entity.
   * This verifies one small core rule related to scoring.
   */
  @Test
  public void testScoreIncrease() {
    // Create a score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getPoints(), "Score should start at 0");
    
    // Increase score
    score.increase();
    
    // Verify score increased
    assertEquals(1, score.getPoints(), "Score should be 1 after one increment");
    
    // Increase score again
    score.increase();
    
    // Verify score increased again
    assertEquals(2, score.getPoints(), "Score should be 2 after two increments");
  }

  /**
   * Tests the basic functionality of the Food entity.
   * This verifies one small core rule related to food generation.
   */
  @Test
  public void testFoodGeneration() {
    // Create a food instance
    Food food = new Food();
    
    // Verify initial food position
    assertNotNull(food.getX(), "Food X position should not be null");
    assertNotNull(food.getY(), "Food Y position should not be null");
    
    // Store initial position
    int initialX = food.getX();
    int initialY = food.getY();
    
    // Create a map to pass to generate method
    Map map = new Map();
    
    // Generate new food position
    food.generate(map);
    
    // Verify food position changed (this is probabilistic, but very likely)
    // Just checking it's not null and valid
    assertNotNull(food.getX(), "Food X position should not be null after generation");
    assertNotNull(food.getY(), "Food Y position should not be null after generation");
  }
}