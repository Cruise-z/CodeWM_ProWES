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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be created without exceptions
    assertNotNull(game);
    
    // Verify initial score is zero
    assertEquals(0, game.getScore());
    
    // Verify that the game components are properly initialized
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird(100, 300, 0.5, -10.0);
    Pipe pipe = new Pipe(100, 150, 3, 80, 500);
    
    // Set pipe heights to create a collision scenario
    pipe.setTopPipeHeight(200);
    pipe.setBottomPipeHeight(200);
    
    // Test collision detection
    boolean collision = game.collisionDetector.detectCollision(bird, pipe);
    
    // Verify collision occurs
    assertTrue(collision);
    
    // Create a bird that should not collide
    Bird birdNoCollision = new Bird(200, 300, 0.5, -10.0);
    
    // Test no collision
    boolean noCollision = game.collisionDetector.detectCollision(birdNoCollision, pipe);
    
    // Verify no collision occurs
    assertFalse(noCollision);
  }

  /**
   * Helper method to check if an object is not null.
   * This is a workaround since assertNotNull is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}