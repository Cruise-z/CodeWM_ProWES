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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify we can instantiate the main class without exception
    assertDoesNotThrow(() -> new Main());
  }

  /**
   * Tests core rule: snake cannot turn 180 degrees.
   * This verifies the snake's direction control logic.
   */
  @Test
  public void testSnakeCannotTurn180Degrees() {
    Snake snake = new Snake();
    
    // Initial direction is RIGHT
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Try to turn down (valid)
    snake.setDirection(java.awt.event.KeyEvent.VK_DOWN);
    assertEquals(Snake.Direction.DOWN, snake.getDirection());
    
    // Try to turn up (invalid - 180 turn)
    snake.setDirection(java.awt.event.KeyEvent.VK_UP);
    assertEquals(Snake.Direction.DOWN, snake.getDirection()); // Should remain DOWN
    
    // Try to turn left (valid)
    snake.setDirection(java.awt.event.KeyEvent.VK_LEFT);
    assertEquals(Snake.Direction.LEFT, snake.getDirection());
    
    // Try to turn right (invalid - 180 turn)
    snake.setDirection(java.awt.event.KeyEvent.VK_RIGHT);
    assertEquals(Snake.Direction.LEFT, snake.getDirection()); // Should remain LEFT
  }
}