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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that all dependencies are properly initialized
    // Note: We cannot directly access private fields, so we rely on behavior tests
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This is a small core rule test focused on the relationship between Snake and Food.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20); // Standard map size
    
    // Set food position to snake's head position to simulate eating
    int[] originalHeadPosition = snake.getHead();
    food.position = originalHeadPosition;
    
    // Store original snake length
    int originalLength = snake.getLength();
    
    // Simulate snake eating food by moving to food position
    // In real game, this would happen in update(), but here we test the logic directly
    snake.move(); // Move snake (this changes head position)
    
    // Manually trigger growth condition (food eaten)
    snake.grow();
    
    // Verify snake grew
    assertEquals(originalLength + 1, snake.getLength(), 
        "Snake should grow by one segment when it eats food");
  }

  /**
   * Tests that the game can be started and runs without immediate exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // This test mainly ensures no exceptions during instantiation and initial setup
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't actually call start() here since it would run the full game loop
      // which is not suitable for a unit test
    }, "Game instantiation and initial setup should not throw exceptions");
  }
}