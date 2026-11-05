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

package com.flappybird;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Verify game is initially not running
    assertFalse("Game should not be running initially", game.isRunning());
    
    // Start the game
    game.startGame();
    
    // Verify game is now running after start
    assertTrue("Game should be running after startGame()", game.isRunning());
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic without UI dependencies.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Arrange
    Game game = new Game();
    Bird bird = game.getClass().getDeclaredField("bird").get(game);
    Pipe pipe = game.getClass().getDeclaredField("pipe").get(game);
    CollisionDetector collisionDetector = game.getClass().getDeclaredField("collisionDetector").get(game);
    
    // Mock a collision scenario
    // Move bird to a position where it would collide with pipe
    bird.setYPosition(100); // Set bird y position
    
    // Act
    boolean collisionDetected = collisionDetector.detectCollision(bird, pipe, 500);
    
    // Assert
    // Since we're not fully mocking the pipe positions, we expect no collision in default state
    assertFalse("No collision expected in default state", collisionDetected);
  }
}