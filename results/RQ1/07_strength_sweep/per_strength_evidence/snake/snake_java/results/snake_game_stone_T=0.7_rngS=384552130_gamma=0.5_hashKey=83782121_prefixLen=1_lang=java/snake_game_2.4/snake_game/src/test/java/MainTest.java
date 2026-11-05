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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a Game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Test that we can call start method without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
  }

  /**
   * Tests the core rule: snake growth when eating food.
   * Verifies that the snake's body increases when food is consumed.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Move the snake to trigger growth
    snake.move();
    
    // Verify that the snake body has grown
    assertEquals(initialSize + 1, snake.getBody().size(), 
        "Snake body should have grown by one segment after eating food");
  }
}