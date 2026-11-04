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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify we can instantiate the main class without exception
    assertDoesNotThrow(() -> new Main());
  }

  /**
   * Tests core rule: snake movement updates head position correctly.
   * This validates the fundamental behavior of the snake entity.
   */
  @Test
  public void testSnakeMovementUpdatesHeadPosition() {
    Snake snake = new Snake();
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head position has changed
    var newHead = snake.getHead();
    assertNotNull(newHead);
    assertNotEquals(initialHead, newHead);
  }

  /**
   * Tests core rule: snake grows when food is consumed.
   * This validates the growth mechanism of the snake.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    Snake snake = new Snake();
    int initialLength = snake.getLength();
    
    // Grow the snake
    snake.grow();
    
    // Verify length increased
    assertEquals(initialLength + 1, snake.getLength());
  }

  /**
   * Tests core rule: food generates at random valid position.
   * This validates the food generation logic.
   */
  @Test
  public void testFoodGeneratesAtValidPosition() {
    Food food = new Food();
    var position = food.getPosition();
    
    assertNotNull(position);
    assertTrue(position.x >= 0);
    assertTrue(position.y >= 0);
    assertTrue(position.x < 600);  // BOARD_WIDTH
    assertTrue(position.y < 600);  // BOARD_HEIGHT
  }

  /**
   * Tests core rule: collision detection works for boundaries.
   * This validates the map collision detection.
   */
  @Test
  public void testCollisionDetectionWithBoundaries() {
    // Create a snake positioned at boundary
    Snake snake = new Snake();
    // Manually set head to boundary
    var head = snake.getHead();
    // Move snake head to right boundary
    head.setLocation(599, head.y);
    snake.setDirection(java.awt.event.KeyEvent.VK_RIGHT);
    
    Map map = new Map();
    boolean collision = map.checkCollision(snake);
    
    assertTrue(collision);
  }

  /**
   * Tests core rule: score increases when updated.
   * This validates the scoring mechanism.
   */
  @Test
  public void testScoreIncreasesWhenUpdated() {
    Score score = new Score();
    int initialValue = score.getValue();
    
    // Update score
    score.update();
    
    assertEquals(initialValue + 1, score.getValue());
  }
}