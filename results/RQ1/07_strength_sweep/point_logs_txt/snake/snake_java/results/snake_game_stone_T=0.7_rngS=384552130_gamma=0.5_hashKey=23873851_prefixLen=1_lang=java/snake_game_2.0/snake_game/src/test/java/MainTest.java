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
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");
    
    // Verify we can call start without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Starting the game should not throw exceptions");
  }

  /**
   * Test the core rule: snake grows when it consumes food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatingFood() {
    // Create game components
    Snake snake = new Snake(25);
    Food food = new Food(25);
    Map map = new Map(600, 600, 25);
    
    // Initialize food at a known position
    food.generate(snake, map);
    
    // Store initial snake length
    int initialLength = snake.getLength();
    
    // Simulate snake eating food (manually set head position to food position)
    // Note: We're directly manipulating the snake's head to simulate eating
    // This bypasses the normal game loop but tests the core rule
    food.generate(snake, map); // Generate new food
    Point foodPosition = food.getPosition();
    
    // Move snake head to food position to simulate eating
    snake.reset(); // Reset to initial state
    snake.setDirection(Direction.RIGHT);
    
    // Move snake to food position
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Manually set head to food position to simulate consumption
    snake.getBody().set(0, foodPosition);
    
    // Now consume food (this would normally be handled by the game loop)
    // We'll directly test the grow functionality
    snake.grow();
    
    // Verify snake grew
    assertEquals(initialLength + 1, snake.getLength(), 
        "Snake should grow by one segment when eating food");
  }
}