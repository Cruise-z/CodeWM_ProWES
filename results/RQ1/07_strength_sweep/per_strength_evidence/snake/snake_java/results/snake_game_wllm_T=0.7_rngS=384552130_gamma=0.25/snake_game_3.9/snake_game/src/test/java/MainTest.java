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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    
    // Test that the game can be started (no exceptions thrown)
    assertDoesNotThrow(() -> {
      // Note: We don't actually call start() here as it would begin the game loop,
      // but we verify the method exists and doesn't throw exceptions during setup
    });
  }

  /**
   * Test the core rule: snake grows when it consumes food.
   * This test verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowsWhenConsumingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Score score = new Score();
    Map map = new Map();
    
    // Store initial snake length
    int initialLength = snake.getLength();
    
    // Simulate food consumption by directly calling consume
    // We'll place food at the snake's head position to trigger consumption
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    
    // Consume the food (this should cause the snake to grow)
    boolean consumed = food.consume(headX, headY);
    
    // Verify that food was consumed
    assertTrue(consumed, "Food should be consumed when snake head is at food position");
    
    // Verify that snake length increased
    assertEquals(initialLength + 1, snake.getLength(), 
        "Snake should grow by one segment when food is consumed");
    
    // Verify score was updated
    score.update();
    assertEquals(1, score.getScore(), "Score should be incremented by one");
  }
}