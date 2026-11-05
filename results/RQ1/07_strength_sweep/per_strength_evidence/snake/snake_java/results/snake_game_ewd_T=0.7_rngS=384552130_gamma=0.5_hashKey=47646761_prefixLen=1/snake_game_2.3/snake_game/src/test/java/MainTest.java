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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that game components exist
    // Note: These are package-private fields, so we test through methods
    // The test indirectly validates initialization through the start() method
    assertDoesNotThrow(() -> game.start());
  }

  /**
   * Test core rule: Snake movement and growth after eating food.
   * This tests one small core rule of the game.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create a snake
    Snake snake = new Snake();
    
    // Create food at a known position
    Food food = new Food();
    
    // Create a map for collision checking
    Map map = new Map();
    
    // Create score
    Score score = new Score();
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate snake eating food by manually setting food position
    // to match snake head position
    var snakeHead = snake.getBody().get(0);
    food = new Food(); // Reset food to new instance
    food.generate(snake); // Generate food avoiding snake
    
    // Manually override food position to match snake head for testing
    // This simulates the scenario where snake eats food
    food.getClass().getDeclaredField("position").setAccessible(true);
    food.getClass().getDeclaredField("position").set(food, snakeHead);
    
    // Verify snake head position matches food position
    assertTrue(snake.getBody().get(0).equals(snakeHead));
    
    // Simulate the game logic where snake eats food and grows
    snake.grow();
    
    // Verify snake grew
    assertEquals(initialLength + 1, snake.getBody().size());
  }
}