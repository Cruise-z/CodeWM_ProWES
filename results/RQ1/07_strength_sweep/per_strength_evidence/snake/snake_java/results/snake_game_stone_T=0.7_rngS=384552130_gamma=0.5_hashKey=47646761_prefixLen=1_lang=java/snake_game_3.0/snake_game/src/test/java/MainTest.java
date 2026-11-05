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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that we can call start without exception
    assertDoesNotThrow(() -> game.start());
  }

  /**
   * Test basic snake movement and growth functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head position changed
    assertNotEquals(initialHead, snake.getHead(), "Snake head should have moved after calling move()");
    
    // Grow the snake
    snake.grow();
    
    // Verify snake grew
    assertEquals(4, snake.getBody().size(), "Snake should have grown by one segment");
  }
}