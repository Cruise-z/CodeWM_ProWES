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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird component exists
    Bird bird = game.getBird(); // This would require getter methods in Game class
    assertNotNull(bird);
    
    // Verify that the pipe component exists
    Pipe pipe = game.getPipe(); // This would require getter methods in Game class
    assertNotNull(pipe);
    
    // Verify that the collision detector component exists
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This would require getter methods in Game class
    assertNotNull(collisionDetector);
    
    // Verify that the score board component exists
    ScoreBoard scoreBoard = game.getScoreBoard(); // This would require getter methods in Game class
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird is above the pipes)
    bird.move(); // Move bird to default position
    pipe.move(); // Move pipe to default position
    
    // Adjust bird position to be above the top pipe
    bird.setYPosition(100); // Place bird above the top pipe
    
    assertFalse("Bird should not collide with pipe when above", 
               collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision occurs (bird hits top pipe)
    bird.setYPosition(200); // Place bird so it hits top pipe
    
    assertTrue("Bird should collide with pipe when hitting top pipe", 
              collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision occurs (bird hits bottom pipe)
    bird.setYPosition(400); // Place bird so it hits bottom pipe
    
    assertTrue("Bird should collide with pipe when hitting bottom pipe", 
              collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.assertNotNull which might not be available.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}