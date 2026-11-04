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
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot directly call start() in a test as it would start the GUI,
      // but we can verify the object creation and initialization work properly
    });
  }

  /**
   * Test the basic scoring rule: score should increment when update() is called.
   */
  @Test
  public void testScoreUpdateRule() {
    Score score = new Score();
    assertEquals(0, score.getScore(), "Initial score should be 0");

    score.update();
    assertEquals(1, score.getScore(), "Score should increment by 1 after update");

    score.update();
    assertEquals(2, score.getScore(), "Score should increment by 1 after second update");
  }

  /**
   * Test that snake can move and grow correctly.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    Snake snake = new Snake();
    assertEquals(3, snake.getBody().size(), "Initial snake length should be 3");

    // Store initial head position
    var initialHead = snake.getHead();

    // Move the snake
    snake.move();

    // Head should have moved
    assertNotEquals(initialHead, snake.getHead(), "Head should have moved after calling move()");

    // Grow the snake
    snake.grow();

    assertEquals(4, snake.getBody().size(), "Snake should grow by 1 segment after calling grow()");
  }

  /**
   * Test that food generation avoids snake body positions.
   */
  @Test
  public void testFoodGenerationAvoidsSnake() {
    Snake snake = new Snake();
    Map map = new Map(600, 600, 25);
    Food food = new Food();

    // Generate food avoiding snake
    food.generate(snake, map);

    // Check that food position doesn't overlap with snake body
    Point foodPosition = food.getClass().getDeclaredField("position").getAccessibleObject().get(food);
    boolean overlaps = false;
    for (Point segment : snake.getBody()) {
      if (segment.equals(foodPosition)) {
        overlaps = true;
        break;
      }
    }
    assertFalse(overlaps, "Generated food should not overlap with snake body");
  }

  /**
   * Test map boundary checking.
   */
  @Test
  public void testMapBoundaryChecking() {
    Map map = new Map(600, 600, 25);
    
    assertTrue(map.isWithinBounds(0, 0), "Position (0,0) should be within bounds");
    assertTrue(map.isWithinBounds(575, 575), "Position (575,575) should be within bounds");
    assertFalse(map.isWithinBounds(-1, 0), "Position (-1,0) should be outside bounds");
    assertFalse(map.isWithinBounds(0, 600), "Position (0,600) should be outside bounds");
  }
}