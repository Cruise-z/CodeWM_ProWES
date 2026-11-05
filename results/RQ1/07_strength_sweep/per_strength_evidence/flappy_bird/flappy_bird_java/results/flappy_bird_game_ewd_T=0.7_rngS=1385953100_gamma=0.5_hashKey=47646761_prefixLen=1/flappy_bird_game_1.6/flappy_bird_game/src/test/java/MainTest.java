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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify initial game state
    assertFalse(game.isRunning());
  }

  /**
   * Test the basic collision detection rule.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Test case 1: No collision when bird is far from pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Move bird away from pipe
    bird.flap(); // Make bird go up
    for (int i = 0; i < 10; i++) {
      bird.move();
    }
    
    // Move pipe away from bird
    pipe.setXPosition(-100); // Move pipe far to the left
    
    // Verify no collision
    assertFalse(detector.detectCollision(bird, pipe));
    
    // Test case 2: Collision when bird hits top pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Position bird to collide with top pipe
    bird.setYPosition(0); // Place bird at top
    pipe.setXPosition(100); // Place pipe nearby
    pipe.setTopPipeHeight(50); // Make top pipe short
    pipe.setBottomPipeHeight(350); // Make bottom pipe long
    
    // Verify collision with top pipe
    assertTrue(detector.detectCollision(bird, pipe));
    
    // Test case 3: Collision when bird hits bottom pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Position bird to collide with bottom pipe
    bird.setYPosition(350); // Place bird near bottom
    pipe.setXPosition(100); // Place pipe nearby
    pipe.setTopPipeHeight(100); // Make top pipe tall
    pipe.setBottomPipeHeight(150); // Make bottom pipe short
    
    // Verify collision with bottom pipe
    assertTrue(detector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if object is not null.
   * This mimics the functionality of Assert.assertNotNull.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}