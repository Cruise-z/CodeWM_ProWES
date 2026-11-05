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
  public void testGameInitializationAndBasicWiring() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game has initialized its components correctly
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial state
    assertEquals(0, game.getScoreBoard().getScore());
    assertFalse(game.getBird().getYPosition() == 0); // Should not be at initial position yet
  }

  /**
   * Tests a small core rule: collision detection with ground.
   * This ensures that the collision detection logic works for a basic case.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Get the bird
    Bird bird = game.getBird();
    
    // Create a list of pipes (empty for this test)
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Initially, there should be no collision
    assertFalse(collisionDetector.detectCollision(bird, pipes));
    
    // Move bird down to ground level
    bird.setYPosition(570); // Close to ground level (550) with bird radius (20)
    
    // Now there should be a collision
    assertTrue(collisionDetector.detectCollision(bird, pipes));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids using Assert.notNull which might not be available in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}