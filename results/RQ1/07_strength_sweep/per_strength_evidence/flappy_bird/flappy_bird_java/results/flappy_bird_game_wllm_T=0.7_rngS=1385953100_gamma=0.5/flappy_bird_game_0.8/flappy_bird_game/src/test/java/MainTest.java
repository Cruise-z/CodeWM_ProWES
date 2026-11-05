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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test basic runtime wiring by ensuring the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exception
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    
    // Verify that the score starts at zero
    assertEquals(0, game.getScore());
  }

  /**
   * Test one small core rule: bird movement and gravity.
   * This test ensures the bird moves correctly due to gravity.
   */
  @Test
  public void testBirdMovementWithGravity() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird once
    bird.move();
    
    // Verify that gravity was applied (velocity should increase)
    assertTrue(bird.getVelocity() > initialVelocity);
    
    // Verify that the bird moved downward (y position should increase)
    assertTrue(bird.getYPosition() > initialY);
  }

  /**
   * Test one small core rule: pipe generation.
   * This test ensures pipes are generated with valid dimensions.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify that the pipe has valid dimensions after generation
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    assertTrue(pipe.getTopPipeY() == 0);
    assertTrue(pipe.getBottomPipeY() > pipe.getTopPipeHeight());
  }

  /**
   * Test one small core rule: collision detection with ground.
   * This test ensures the game detects when the bird hits the ground.
   */
  @Test
  public void testCollisionDetectionWithGround() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Create a new collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move the bird down to hit the ground
    // We need to adjust the bird's position to be near the ground
    bird = new Bird(); // Reset to default position
    bird.flap(); // Make sure we have some initial velocity
    for (int i = 0; i < 100; i++) { // Move the bird down enough to hit ground
      bird.move();
    }
    
    // Verify that collision is detected when bird hits the ground
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.assertNotNull which might not be available in all versions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}