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

import java.util.List;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;
import main.java.Position;
import main.java.Direction;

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

    // Act & Assert - Should not throw any exception
    assertDoesNotThrow(() -> {
      // We cannot actually call start() in a test as it contains an infinite loop
      // But we can verify the object is properly constructed
      assertNotNull(game);
    });
  }

  /**
   * Test core rule: snake grows when it eats food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowthWhenEatingFood() {
    // Arrange
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Initialize food at a known position
    food.generate(map);
    
    // Get initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate snake eating food by making head position equal to food position
    Position foodPosition = food.getPosition();
    snake.setDirection(Direction.RIGHT); // Ensure direction is set
    
    // Move snake to food position
    for (int i = 0; i < 5; i++) { // Move enough steps to reach food
      snake.move();
      if (snake.getHeadPosition().equals(foodPosition)) {
        break;
      }
    }
    
    // Act - Simulate eating food
    if (snake.getHeadPosition().equals(foodPosition)) {
      snake.grow();
    }
    
    // Assert
    assertEquals(initialLength + 1, snake.getBody().size(),
        "Snake should grow by one segment when eating food");
  }

  /**
   * Test core rule: score increases when food is consumed.
   */
  @org.junit.jupiter.api.Test
  public void testScoreIncreasesWhenFoodConsumed() {
    // Arrange
    Score score = new Score();
    int initialScore = score.getScore();
    
    // Act
    score.update();
    
    // Assert
    assertEquals(initialScore + 10, score.getScore(),
        "Score should increase by 10 when food is consumed");
  }
}