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
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify initial game state
    assertFalse(game.isRunning);
    assertEquals(0, game.getScore());
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where bird and pipe do NOT collide
    bird = new Bird(); // Default position: x=100, y=300
    pipe = new Pipe(); // Default position: x=800, topPipeHeight=300, gap=150
    
    // Move bird to a position where no collision should occur
    bird.flap(); // This sets velocity to -10
    bird.move(); // Apply gravity and update position
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Set up a scenario where bird and pipe DO collide
    // Move bird to overlap with pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Set velocity to -10
    bird.move(); // Move bird up
    bird.move(); // Move bird up again
    bird.move(); // Move bird up again
    
    // Move pipe to a position where collision should occur
    pipe = new Pipe(); // Default pipe position
    pipe.setXPosition(100); // Move pipe closer to bird horizontally
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to verify object is not null.
   * This avoids importing Assert.assertNotNull which might not be available in all test environments.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}