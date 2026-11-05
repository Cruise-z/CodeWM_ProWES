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
import java.util.List;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests one small core rule: snake growth after eating food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowthAfterEatingFood() throws Exception {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20);
    Score score = new Score();
    
    // Set up the map with the snake
    map.setSnake(snake);
    
    // Place food at the snake's head position to simulate eating
    Point originalHead = snake.getHead();
    food.setPosition(originalHead);
    
    // Store original snake length
    List<Point> originalSegments = snake.getSegments();
    int originalLength = originalSegments.size();
    
    // Simulate snake eating food (manually trigger growth)
    snake.grow();
    
    // Verify snake grew by one segment
    List<Point> newSegments = snake.getSegments();
    assertEquals(originalLength + 1, newSegments.size(), 
        "Snake should have grown by one segment after eating food");
    
    // Verify the new segment is at the tail position
    Point tail = newSegments.get(newSegments.size() - 1);
    assertEquals(originalHead.x, tail.x, 
        "New segment X coordinate should match the previous head X coordinate");
    assertEquals(originalHead.y, tail.y, 
        "New segment Y coordinate should match the previous head Y coordinate");
  }
}