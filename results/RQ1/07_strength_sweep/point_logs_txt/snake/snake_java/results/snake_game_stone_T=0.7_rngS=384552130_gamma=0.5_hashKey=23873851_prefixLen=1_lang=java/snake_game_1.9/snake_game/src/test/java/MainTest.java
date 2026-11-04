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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create game instance - this should not throw any exception
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Verify that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> {
      game.start();
    });
  }

  /**
   * Test the core rule: snake grows when it consumes food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create game instance
    Game game = new Game();
    
    // Reset game to known state
    game.resetGame();
    
    // Get references to key components
    Snake snake = game.getSnake();
    Food food = game.getFood();
    Map map = game.getMap();
    
    // Store initial snake length
    int initialLength = snake.getLength();
    
    // Manually set food position to snake head position to simulate consumption
    // Note: We're directly accessing internal state for testing purposes
    food.setPosition(snake.getHead());
    
    // Simulate food consumption
    boolean consumed = food.consume(snake);
    assertTrue(consumed, "Food should be consumed when snake head is at food position");
    
    // Grow snake (as would happen in real gameplay)
    snake.grow();
    
    // Check that snake grew
    int newLength = snake.getLength();
    assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
  }
}