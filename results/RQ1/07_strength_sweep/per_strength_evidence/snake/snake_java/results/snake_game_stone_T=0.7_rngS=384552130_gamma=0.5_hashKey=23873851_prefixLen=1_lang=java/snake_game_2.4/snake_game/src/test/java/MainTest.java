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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot directly call start() in a test environment without a proper GUI context,
      // but we can verify the object creation and initial state setup works correctly.
      assertNotNull(game);
    });
  }

  /**
   * Test the core rule: snake grows when it consumes food.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a snake and a food item
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(600, 600, 25);
    
    // Place food at a known position
    food.generate(snake, map);
    Point foodPosition = food.getPosition();
    
    // Move snake to food position to simulate consumption
    // First, we need to move the snake to the food position
    // Since we're in a test environment, we'll directly manipulate the snake's head
    Point originalHead = snake.getHead();
    snake.reset(); // Reset to initial state
    snake.setDirection(Direction.RIGHT); // Set a direction for consistent testing
    
    // Manually adjust snake head to food position for testing
    snake.getBody().set(0, new Point(foodPosition.x, foodPosition.y));
    
    // Verify snake head is at food position before consuming
    assertTrue(snake.getHead().equals(foodPosition));
    
    // Simulate food consumption
    boolean consumed = food.consume(snake);
    assertTrue(consumed, "Food should be consumed when snake head is at food position");
    
    // Grow snake (simulating what happens in Game.update())
    snake.grow();
    
    // Verify snake grew (length increased by 1)
    assertEquals(4, snake.getBody().size(), "Snake should have grown by one segment");
  }
}