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
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call start() here as it would launch the GUI
      // Instead, we just verify the object can be created
    });
  }

  /**
   * Test core rule: snake growth when eating food.
   * This verifies the basic logic of snake growth.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a snake
    Snake snake = new Snake();
    
    // Store initial length
    int initialLength = snake.getLength();
    
    // Grow the snake
    snake.grow();
    
    // Verify the length increased
    assertEquals(initialLength + 1, snake.getLength(), 
        "Snake should grow by one segment when grow() is called");
  }
}