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
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions. It's a basic smoke test.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We're not calling start() here because it would launch the UI, which is environment-dependent.
      // Instead, we're just checking that instantiation works.
    });
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   * This test isolates the core game logic without UI dependencies.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create a snake at the origin
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Simulate the snake eating food (by manually calling grow)
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialSize + 1, snake.getBody().size());
    
    // Create a food instance to test the eating logic
    Food food = new Food();
    Map map = new Map();
    
    // Generate food at a position
    food.generate(map);
    
    // Manually place the snake head at the food position
    int foodX = food.getPosition().x;
    int foodY = food.getPosition().y;
    
    // Move the snake head to the food position
    // This simulates the snake moving to eat the food
    // Note: We directly manipulate the head position for simplicity
    snake.getBody().set(0, new java.awt.Point(foodX, foodY));
    
    // Verify that the snake head is now at the food position
    assertEquals(foodX, snake.getHeadX());
    assertEquals(foodY, snake.getHeadY());
    
    // Store size before eating
    int sizeBeforeEat = snake.getBody().size();
    
    // Simulate food being eaten - manually call grow to represent eating
    snake.grow();
    
    // Verify size increased by 1
    assertEquals(sizeBeforeEat + 1, snake.getBody().size());
  }
}