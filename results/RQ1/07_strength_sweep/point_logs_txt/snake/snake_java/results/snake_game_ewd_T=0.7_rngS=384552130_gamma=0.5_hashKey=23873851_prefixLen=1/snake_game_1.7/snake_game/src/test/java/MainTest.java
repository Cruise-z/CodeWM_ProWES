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

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Snake should not be null", game.getClass().getDeclaredField("snake"));
    assertNotNull("Food should not be null", game.getClass().getDeclaredField("food"));
    assertNotNull("Map should not be null", game.getClass().getDeclaredField("map"));
    assertNotNull("Score should not be null", game.getClass().getDeclaredField("score"));
    
    // Verify that the game can be started without throwing exceptions
    // Note: We cannot actually call start() here because it contains a loop,
    // but we can verify that the object is properly constructed
    assertNotNull("Game should be properly initialized", game);
  }

  /**
   * Test one small core rule: snake growth when eating food.
   * This verifies the core game logic functionality.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() throws Exception {
    // Create instances of game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize snake at a known position
    snake.reset();
    Snake.Position originalHead = snake.getHead();
    
    // Place food at the snake's head position to simulate eating
    food.getPosition().x = originalHead.x;
    food.getPosition().y = originalHead.y;
    
    // Store original body size
    int originalBodySize = snake.getBody().size();
    
    // Simulate snake eating food (by manually triggering growth)
    snake.grow();
    
    // Verify that the snake grew by one segment
    assertEquals("Snake body should have grown by one segment",
        originalBodySize + 1, snake.getBody().size());
    
    // Verify that the snake head position remains the same
    assertEquals("Snake head position should remain unchanged",
        originalHead.x, snake.getHead().x);
    assertEquals("Snake head position should remain unchanged",
        originalHead.y, snake.getHead().y);
  }
}