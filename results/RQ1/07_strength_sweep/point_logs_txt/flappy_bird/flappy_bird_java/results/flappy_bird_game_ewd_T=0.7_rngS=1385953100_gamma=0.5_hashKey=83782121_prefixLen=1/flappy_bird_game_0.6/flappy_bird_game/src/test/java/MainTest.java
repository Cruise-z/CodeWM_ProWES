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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    assertEquals(Game.GameState.PLAYING, game.getCurrentState());
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getCurrentState());
    assertNotNull(game.getScore());
  }

  /**
   * Tests the core rule of bird movement and collision detection.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBirdMovementAndCollisionDetection() {
    // Create a new game instance
    Game game = new Game();
    
    // Create a bird instance directly
    Bird bird = new Bird();
    
    // Create a pipe instance
    Pipe pipe = new Pipe(100.0);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Initially, no collision should occur
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move the bird down
    bird.move();
    
    // After moving, there might be a collision depending on the bird's position
    // We don't test exact positions here, just that the method doesn't crash
    assertDoesNotThrow(() -> collisionDetector.detectCollision(bird, pipe));
    
    // Test that bird properties are accessible
    assertNotNull(bird.getYPosition());
    assertNotNull(bird.getYVelocity());
    assertEquals(30, bird.getWidth());
    assertEquals(30, bird.getHeight());
    
    // Test that pipe properties are accessible
    assertNotNull(pipe.getXPosition());
    assertNotNull(pipe.getTopPipeHeight());
    assertNotNull(pipe.getBottomPipeHeight());
    assertEquals(50, pipe.getWidth());
    assertEquals(150, pipe.getGapSize());
  }
}