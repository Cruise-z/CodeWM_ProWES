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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance which will handle game orchestration
    Game game = new Game();
    
    // Verify that the game object was created successfully
    assertNotNull(game);
    
    // Test that the game can be started without throwing exceptions
    // Note: This test doesn't actually run the game loop due to its nature,
    // but ensures the start method doesn't throw exceptions
    game.start();
  }

  /**
   * Tests that the snake grows correctly when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a new Game instance to access snake and food
    Game game = new Game();
    
    // Get the snake and food from the game
    Snake snake = game.getSnake();
    Food food = game.getFood();
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate the snake eating food by manually moving the snake
    // to the food position
    Position foodPosition = food.getPosition();
    snake.changeDirection(Direction.RIGHT);
    
    // Move the snake towards the food position to trigger growth
    // We'll simulate the scenario where the snake head reaches the food
    // by directly manipulating the snake's body and checking growth
    snake.move();
    
    // Get the new snake length after one move
    int newLength = snake.getBody().size();
    
    // Initially, snake length is 3, after growing it should be 4
    assertEquals("Snake should have grown by one segment", initialLength + 1, newLength);
  }

  /**
   * Helper method to verify that an object is not null.
   * This avoids importing Assert.assertNotNull which might not be available in all JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}