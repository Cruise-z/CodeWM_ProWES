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
   * This verifies that all core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance without exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the game has all required components
    Bird bird = game.getBird(); // This would require adding a getter in Game.java
    Pipe pipe = game.getPipe(); // This would require adding a getter in Game.java
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This would require adding a getter in Game.java
    ScoreBoard scoreBoard = game.getScoreBoard(); // This would require adding a getter in Game.java
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This ensures the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above pipe)
    bird = new Bird();
    bird.move(); // Move bird down
    pipe = new Pipe();
    pipe.setPassed(); // Mark pipe as passed
    
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision (bird hits top pipe)
    bird = new Bird();
    bird.move(); // Move bird down to hit top pipe
    pipe = new Pipe();
    pipe.setPassed(); // Mark pipe as passed
    
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
  
  /**
   * Helper method to verify non-null objects.
   * This avoids importing Assert.assertNotNull directly.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}