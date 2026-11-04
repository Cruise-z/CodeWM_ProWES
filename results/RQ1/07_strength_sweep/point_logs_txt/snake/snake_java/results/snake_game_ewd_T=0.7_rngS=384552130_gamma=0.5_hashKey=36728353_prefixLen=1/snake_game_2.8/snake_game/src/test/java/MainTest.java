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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert
    // Just checking that instantiation and start don't throw exceptions
    game.start();
  }

  /**
   * Tests that the snake can move and grow correctly.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Arrange
    Snake snake = new Snake();
    Point initialHead = snake.getHead();
    
    // Act
    snake.move();
    Point afterMoveHead = snake.getHead();
    
    // Assert
    // Head should have moved one step to the right (default direction)
    assertEquals(initialHead.x + 1, afterMoveHead.x);
    assertEquals(initialHead.y, afterMoveHead.y);
    
    // Act
    snake.grow();
    Point afterGrowHead = snake.getHead();
    int bodySizeAfterGrow = snake.getBody().size();
    
    // Assert
    // Snake should have grown by one segment
    assertEquals(4, bodySizeAfterGrow);
    // Head position should remain the same after growing
    assertEquals(afterMoveHead, afterGrowHead);
  }

  /**
   * Tests that food generation works correctly.
   */
  @Test
  public void testFoodGeneration() {
    // Arrange
    Food food = new Food();
    Map map = new Map();
    
    // Act
    food.generate(map);
    Point foodPosition = food.getPosition();
    
    // Assert
    // Food should be positioned at the default location
    assertEquals(5, foodPosition.x);
    assertEquals(5, foodPosition.y);
  }

  /**
   * Tests that the map correctly detects collisions.
   */
  @Test
  public void testMapCollisionDetection() {
    // Arrange
    Map map = new Map();
    Snake snake = new Snake();
    
    // Act & Assert
    // Normal snake should not collide with boundaries
    assertFalse(map.checkCollision(snake));
    
    // Move snake out of bounds
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 15; i++) {
      snake.move();
    }
    
    // Snake should now collide with left boundary
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests that scoring works correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    Score score = new Score();
    
    // Act
    score.update();
    int scoreAfterOneUpdate = score.getCurrentScore();
    
    // Assert
    assertEquals(10, scoreAfterOneUpdate);
    
    // Act
    score.update();
    int scoreAfterTwoUpdates = score.getCurrentScore();
    
    // Assert
    assertEquals(20, scoreAfterTwoUpdates);
  }
}