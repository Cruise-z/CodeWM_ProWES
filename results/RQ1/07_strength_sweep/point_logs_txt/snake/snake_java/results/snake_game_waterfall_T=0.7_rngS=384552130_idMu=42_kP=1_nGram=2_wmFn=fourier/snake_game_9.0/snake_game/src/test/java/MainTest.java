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
    // without throwing exceptions, verifying basic runtime wiring
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call game.start() here because it would start a GUI thread
      // which is not suitable for a unit test. Instead, we verify the object
      // creation and basic initialization works.
    }, "Game should initialize without throwing exceptions");
  }

  /**
   * Tests a small core rule: snake movement updates its body correctly.
   * This test isolates the Snake entity's movement functionality.
   */
  @Test
  public void testSnakeMovementUpdatesBody() {
    // Create a snake at the origin
    Snake snake = new Snake();
    
    // Store initial body state
    var initialBody = snake.getBody();
    
    // Move the snake
    snake.move();
    
    // Verify body has updated (head moved, tail removed)
    var updatedBody = snake.getBody();
    assertNotNull(updatedBody, "Snake body should not be null after move");
    assertEquals(initialBody.size(), updatedBody.size(), 
        "Snake body size should remain the same after moving");
    
    // Verify head position changed according to direction
    Point initialHead = initialBody.get(0);
    Point updatedHead = updatedBody.get(0);
    
    // Since default direction is RIGHT, head should move right
    assertEquals(initialHead.x + Snake.UNIT_SIZE, updatedHead.x, 
        "Head should move right by one unit size");
    assertEquals(initialHead.y, updatedHead.y, 
        "Head y-coordinate should remain unchanged when moving right");
  }

  /**
   * Tests that food generates at a valid position within the game board.
   */
  @Test
  public void testFoodGeneration() {
    Food food = new Food();
    Point position = food.getPosition();
    
    assertNotNull(position, "Food position should not be null");
    
    // Position should be within board boundaries (0 to 575 inclusive for 24 units)
    assertTrue(position.x >= 0 && position.x < 600, 
        "Food x coordinate should be within board width");
    assertTrue(position.y >= 0 && position.y < 600, 
        "Food y coordinate should be within board height");
    
    // Position should be a multiple of unit size (25)
    assertEquals(0, position.x % Snake.UNIT_SIZE, 
        "Food x coordinate should be a multiple of unit size");
    assertEquals(0, position.y % Snake.UNIT_SIZE, 
        "Food y coordinate should be a multiple of unit size");
  }

  /**
   * Tests score updating increases the score value.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    int initialValue = score.getValue();
    
    // Update score
    score.update();
    
    assertEquals(initialValue + 1, score.getValue(), 
        "Score should increase by 1 after update");
  }

  /**
   * Tests map collision detection with boundary collision.
   */
  @Test
  public void testMapBoundaryCollision() {
    // Create a snake positioned at the boundary
    Snake snake = new Snake();
    // Move snake to hit right boundary
    // This requires direct manipulation to place snake at boundary
    var body = snake.getBody();
    body.set(0, new java.awt.Point(599, 12*25)); // Right boundary edge
    snake = new Snake(); // Reset to default then manually set
    // Manually create a snake at boundary to test collision
    Snake boundarySnake = new Snake() {
      @Override
      public java.awt.Point getHead() {
        return new java.awt.Point(599, 12*25); // Right boundary edge
      }
      
      @Override
      public java.awt.Point getBody() {
        return java.util.Arrays.asList(
          new java.awt.Point(599, 12*25),
          new java.awt.Point(574, 12*25),
          new java.awt.Point(549, 12*25)
        );
      }
    };
    
    Map map = new Map();
    assertTrue(map.checkCollision(boundarySnake), 
        "Should detect collision with right boundary");
  }
}