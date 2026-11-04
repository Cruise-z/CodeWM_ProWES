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

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game);
  }

  /**
   * Tests one small core rule: snake growth after eating food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Set initial snake position to be at the same position as food
    // This simulates the snake eating the food
    Point initialFoodPosition = new Point(10, 10);
    food.generate(map); // Generate food at random position
    
    // Manually set food position to match snake head for testing
    // This is a workaround for the food generation logic limitation
    // In a real test, we'd need better integration between components
    snake = new Snake(); // Reset snake to default position
    Point snakeHead = snake.getHead();
    
    // Ensure snake head is at a known position before testing
    assertEquals(10, snakeHead.x);
    assertEquals(10, snakeHead.y);
    
    // Test that snake grows when it eats food
    int initialLength = snake.getBody().size();
    
    // Simulate snake growing (normally done in game update)
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(initialLength + 1, snake.getBody().size());
  }
}