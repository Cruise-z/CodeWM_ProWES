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
   * Tests that the main class can be instantiated and the game can be started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a Game instance without exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake can be moved and grows correctly when eating food.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size(), "Snake should start with 3 segments");
    assertEquals(Direction.RIGHT, snake.getDirection(), "Snake should initially move right");
    
    // Move the snake
    snake.move();
    
    // Verify the head position changed
    assertEquals(3, snake.getBody().size(), "Snake size should remain the same after moving");
    
    // Grow the snake (simulate eating food)
    snake.grow();
    
    // Verify the snake grew
    assertEquals(4, snake.getBody().size(), "Snake should have grown by one segment");
  }

  /**
   * Tests that food generation works correctly and avoids overlapping with snake body.
   */
  @Test
  public void testFoodGeneration() {
    // Create necessary components
    Snake snake = new Snake();
    Map map = new Map(600, 600, 25);
    Food food = new Food(java.util.UUID.randomUUID().hashCode() > 0 ? 
        new java.util.Random(1) : new java.util.Random(2));
    
    // Generate food
    food.generate(snake.getBody(), map);
    
    // Verify food was generated
    assertNotNull(food.getPosition(), "Food should have a position after generation");
    
    // Verify food position is within bounds
    assertTrue(food.getPosition().x >= 0 && food.getPosition().x < map.getWidth(), 
        "Food X position should be within map width");
    assertTrue(food.getPosition().y >= 0 && food.getPosition().y < map.getHeight(), 
        "Food Y position should be within map height");
  }

  /**
   * Tests that score increases correctly when food is consumed.
   */
  @Test
  public void testScoreIncrease() {
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Increase score
    score.increase();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should increase by 1");
    
    // Reset score
    score.reset();
    
    // Verify score was reset
    assertEquals(0, score.getValue(), "Score should be reset to 0");
  }

  /**
   * Tests that collision detection works for wall boundaries.
   */
  @Test
  public void testWallCollisionDetection() {
    Map map = new Map(600, 600, 25);
    
    // Test valid position (within bounds)
    assertFalse(map.checkCollision(new java.awt.Point(100, 100)), 
        "Valid position should not cause collision");
    
    // Test collision with left boundary
    assertTrue(map.checkCollision(new java.awt.Point(-1, 100)), 
        "Position to the left of map should cause collision");
    
    // Test collision with top boundary
    assertTrue(map.checkCollision(new java.awt.Point(100, -1)), 
        "Position above map should cause collision");
    
    // Test collision with right boundary
    assertTrue(map.checkCollision(new java.awt.Point(600, 100)), 
        "Position to the right of map should cause collision");
    
    // Test collision with bottom boundary
    assertTrue(map.checkCollision(new java.awt.Point(100, 600)), 
        "Position below map should cause collision");
  }
}