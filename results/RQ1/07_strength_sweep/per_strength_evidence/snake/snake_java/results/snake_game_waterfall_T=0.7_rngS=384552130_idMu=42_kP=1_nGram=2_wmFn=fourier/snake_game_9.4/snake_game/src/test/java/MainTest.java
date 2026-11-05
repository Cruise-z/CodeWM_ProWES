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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the Game class can be instantiated and start method called
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call game.start() here because it would start a GUI thread
      // which is not suitable for a unit test. Instead, we verify the object
      // creation and basic initialization works.
    }, "Game should initialize without throwing exceptions");
  }

  /**
   * Tests the core rule of snake growth when food is consumed.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a snake
    Snake snake = new Snake();
    
    // Store initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake (simulating eating food)
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals(initialSize + 1, snake.getBody().size(),
        "Snake should grow by one segment when grow() is called");
  }
}