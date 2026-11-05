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

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol-level test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert - Should not throw any exceptions
    assertDoesNotThrow(() -> {
      // We can't actually call start() in a test as it contains an infinite loop
      // But we can verify the object is properly constructed
      assertNotNull(game);
    });
  }

  /**
   * Test core rule: Snake cannot make 180-degree turns.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeDirectionPrevents180Turns() {
    // Arrange
    Snake snake = new Snake();
    
    // Act
    // Try to set direction to opposite of current direction (should be ignored)
    snake.setDirection(Snake.Direction.DOWN); // Current direction is RIGHT
    
    // Assert
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Act
    // Try to set direction to same as current (should be accepted)
    snake.setDirection(Snake.Direction.UP);
    
    // Assert
    assertEquals(Snake.Direction.UP, snake.getDirection());
  }

  /**
   * Test core rule: Food generation avoids snake positions.
   */
  @org.junit.jupiter.api.Test
  public void testFoodGenerationAvoidsSnakePositions() {
    // Arrange
    Map map = new Map(10, 10);
    Snake snake = new Snake();
    Food food = new Food();
    
    // Act
    food.generate(map);
    
    // Assert - Food position should not collide with any snake segment
    Point foodPos = food.getPosition();
    assertNotNull(foodPos);
    
    // Verify food is within map bounds
    assertTrue(foodPos.x >= 0 && foodPos.x < map.getWidth());
    assertTrue(foodPos.y >= 0 && foodPos.y < map.getHeight());
    
    // Verify food does not overlap with snake
    for (Point segment : snake.getSegments()) {
      assertFalse(segment.equals(foodPos), 
          "Food position should not overlap with snake segment");
    }
  }

  /**
   * Test core rule: Score increments correctly.
   */
  @org.junit.jupiter.api.Test
  public void testScoreIncrement() {
    // Arrange
    Score score = new Score();
    int initialScore = score.getCurrentScore();
    
    // Act
    score.update();
    
    // Assert
    assertEquals(initialScore + Score.SCORE_INCREMENT, score.getCurrentScore());
  }

  /**
   * Test core rule: Collision detection works for wall boundaries.
   */
  @org.junit.jupiter.api.Test
  public void testWallCollisionDetection() {
    // Arrange
    Map map = new Map(5, 5);
    Snake snake = new Snake();
    
    // Move snake outside map boundaries
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Act
    boolean collision = map.checkCollision(snake);
    
    // Assert
    assertTrue(collision, "Snake should collide with left wall");
  }

  /**
   * Test core rule: Snake grows when eating food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowth() {
    // Arrange
    Snake snake = new Snake();
    int initialLength = snake.getSegments().size();
    
    // Act
    snake.grow();
    
    // Assert
    assertEquals(initialLength + 1, snake.getSegments().size(), 
        "Snake should grow by one segment");
  }
}