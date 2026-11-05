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
   * Test that the game can be started and run without throwing exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertFalse(game.getPipes().isEmpty());
  }

  /**
   * Test the collision detection rule with a simple case.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector detector = game.new CollisionDetector();
    
    // Create a bird at ground level (should collide)
    Bird bird = new Bird();
    bird.setYPosition(580); // Near ground level
    
    // Create a pipe with no gap (should cause collision)
    Pipe pipe = new Pipe();
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(500);
    pipe.setBottomPipeHeight(50);
    
    // Test collision detection
    boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    assertTrue("Bird should collide with pipe at ground level", collision);
  }
  
  /**
   * Helper method to check if object is not null.
   * This avoids importing Assert.assertNotNull directly.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}