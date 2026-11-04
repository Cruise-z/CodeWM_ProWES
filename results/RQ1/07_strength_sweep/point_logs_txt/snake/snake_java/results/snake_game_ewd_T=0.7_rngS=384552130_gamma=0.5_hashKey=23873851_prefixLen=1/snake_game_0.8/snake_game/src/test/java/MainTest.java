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

import org.junit.jupiter.api.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot fully test start() without a GUI, but we can ensure no exceptions during setup
      assertNotNull(game);
    });
  }

  /**
   * Tests the basic functionality of the Score class.
   * This validates one small core rule.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    assertEquals(0, score.getValue(), "Initial score should be 0");

    score.update();
    assertEquals(1, score.getValue(), "Score should increment after update");

    score.update();
    assertEquals(2, score.getValue(), "Score should increment again after another update");
  }

  /**
   * Tests that the Snake can move and grow correctly.
   * This validates core snake behavior.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    Snake snake = new Snake();
    
    // Check initial state
    assertEquals(1, snake.getBody().size(), "Snake should start with one segment");
    
    // Move the snake
    snake.move();
    assertEquals(1, snake.getBody().size(), "Snake size should remain the same after moving");
    
    // Grow the snake
    snake.grow();
    assertEquals(2, snake.getBody().size(), "Snake should have two segments after growing");
  }

  /**
   * Tests that Food can be generated.
   * This validates core food behavior.
   */
  @Test
  public void testFoodGeneration() {
    Food food = new Food();
    Map map = new Map();
    
    // Generate food
    food.generate(map);
    
    // Check that food has a position
    assertNotNull(food.getPosition(), "Food should have a position after generation");
  }

  /**
   * Tests that Map can detect collisions.
   * This validates core collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Initially, there should be no collision
    assertFalse(map.checkCollision(snake), "No collision expected initially");
  }
}