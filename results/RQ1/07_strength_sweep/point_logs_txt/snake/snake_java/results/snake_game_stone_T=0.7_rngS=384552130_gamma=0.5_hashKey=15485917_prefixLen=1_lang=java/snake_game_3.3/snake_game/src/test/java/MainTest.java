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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without exception
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that all dependencies are properly initialized
    // Note: We cannot directly test the internal state due to encapsulation,
    // but we can verify that the constructor sets up components correctly
    assertDoesNotThrow(() -> {
      // This should not throw any exceptions
      game = new Game();
    }, "Game construction should not throw exceptions");
  }

  /**
   * Tests one small core rule: Snake movement direction validation.
   * Ensures that the snake cannot make 180-degree turns.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeDirectionValidation() {
    Snake snake = new Snake();
    
    // Verify initial direction
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
        "Snake should start facing right");
    
    // Try to turn 180 degrees (should not change direction)
    snake.setDirection(Snake.Direction.LEFT);
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(),
        "Snake should not be able to turn 180 degrees immediately");
    
    // Try to turn 90 degrees (should change direction)
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(),
        "Snake should be able to turn 90 degrees");
  }

  /**
   * Tests that the Snake's body initialization works correctly.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeInitialization() {
    Snake snake = new Snake();
    
    // Check initial size
    assertEquals(3, snake.getBody().size(), 
        "Snake should have initial size of 3");
    
    // Check initial position
    assertEquals(new Snake.Position(10, 10), snake.getHead(),
        "Snake head should start at position (10, 10)");
    
    // Check body positions
    assertEquals(new Snake.Position(10, 10), snake.getBody().get(0),
        "First body segment should be at head position");
    assertEquals(new Snake.Position(9, 10), snake.getBody().get(1),
        "Second body segment should be at (9, 10)");
    assertEquals(new Snake.Position(8, 10), snake.getBody().get(2),
        "Third body segment should be at (8, 10)");
  }

  /**
   * Tests basic Map functionality including boundary checking.
   */
  @org.junit.jupiter.api.Test
  public void testMapBoundaryChecking() {
    Map map = new Map(10, 10);
    
    // Test position within bounds
    assertTrue(map.isWithinBounds(new Snake.Position(5, 5)),
        "Position (5, 5) should be within bounds");
    
    // Test position at boundary
    assertTrue(map.isWithinBounds(new Snake.Position(0, 0)),
        "Position (0, 0) should be within bounds");
    assertTrue(map.isWithinBounds(new Snake.Position(9, 9)),
        "Position (9, 9) should be within bounds");
    
    // Test position outside bounds
    assertFalse(map.isWithinBounds(new Snake.Position(-1, 5)),
        "Position (-1, 5) should be outside bounds");
    assertFalse(map.isWithinBounds(new Snake.Position(10, 5)),
        "Position (10, 5) should be outside bounds");
    assertFalse(map.isWithinBounds(new Snake.Position(5, -1)),
        "Position (5, -1) should be outside bounds");
    assertFalse(map.isWithinBounds(new Snake.Position(5, 10)),
        "Position (5, 10) should be outside bounds");
  }

  /**
   * Tests Score functionality.
   */
  @org.junit.jupiter.api.Test
  public void testScoreFunctionality() {
    Score score = new Score();
    
    // Check initial score
    assertEquals(0, score.getScore(), "Initial score should be 0");
    
    // Update score
    score.update();
    assertEquals(10, score.getScore(), "Score should increase by 10");
    
    // Update score again
    score.update();
    assertEquals(20, score.getScore(), "Score should increase by another 10");
    
    // Reset score
    score.reset();
    assertEquals(0, score.getScore(), "Score should reset to 0");
  }
}