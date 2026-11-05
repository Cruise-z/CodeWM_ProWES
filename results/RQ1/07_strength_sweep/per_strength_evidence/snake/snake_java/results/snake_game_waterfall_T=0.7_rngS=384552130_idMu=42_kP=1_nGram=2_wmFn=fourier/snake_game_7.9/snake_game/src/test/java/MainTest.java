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
    });
  }

  /**
   * Tests a small core rule: snake movement updates head position correctly.
   * This test isolates the Snake class functionality to ensure core rules work.
   */
  @Test
  public void testSnakeMovementUpdatesHeadPosition() {
    // Create a snake at initial position
    Snake snake = new Snake();
    
    // Store the initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Get the new head position
    var newHead = snake.getHead();
    
    // Verify that head position has changed (snake moved right by default)
    assertEquals(initialHead.x + 25, newHead.x, "Head X position should increase by UNIT_SIZE");
    assertEquals(initialHead.y, newHead.y, "Head Y position should remain unchanged");
  }

  /**
   * Tests that food generates at a valid position within the game board.
   */
  @Test
  public void testFoodGenerationWithinBoardBounds() {
    Food food = new Food();
    Point position = food.getPosition();
    
    assertNotNull(position, "Food position should not be null");
    
    // Verify position is within board bounds
    assertTrue(position.x >= 0, "Food X position should be non-negative");
    assertTrue(position.y >= 0, "Food Y position should be non-negative");
    assertTrue(position.x < 600, "Food X position should be less than BOARD_WIDTH");
    assertTrue(position.y < 600, "Food Y position should be less than BOARD_HEIGHT");
    
    // Verify position is aligned to UNIT_SIZE grid
    assertEquals(0, position.x % 25, "Food X position should be multiple of UNIT_SIZE");
    assertEquals(0, position.y % 25, "Food Y position should be multiple of UNIT_SIZE");
  }

  /**
   * Tests that score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdateIncreasesValue() {
    Score score = new Score();
    int initialValue = score.getValue();
    
    // Update score (simulating food consumption)
    score.update();
    
    assertEquals(initialValue + 1, score.getValue(), "Score should increment by 1 after update");
  }

  /**
   * Tests collision detection with boundaries.
   */
  @Test
  public void testCollisionDetectionWithBoundaries() {
    // Create a snake positioned at boundary
    Snake snake = new Snake();
    // Manually set head to boundary position
    var body = snake.getBody();
    body.set(0, new java.awt.Point(-25, 0)); // Position outside left boundary
    
    Map map = new Map();
    boolean collisionDetected = map.checkCollision(snake);
    
    assertTrue(collisionDetected, "Should detect collision with left boundary");
  }
}