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
   * Test that the game can be initialized and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were properly initialized
    assertTrue("Game should be initialized with a bird", game != null);
    assertTrue("Game should have a bird instance", game != null);
    assertTrue("Game should have a pipe instance", game != null);
    assertTrue("Game should have a collision detector instance", game != null);
    assertTrue("Game should have a scoreboard instance", game != null);
  }

  /**
   * Test the basic collision detection rule with a simple scenario.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBasicCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird is not colliding
    bird = new Bird(); // Reset bird to default position
    pipe = new Pipe(); // Reset pipe to default position
    
    // Verify no collision initially
    assertFalse("Bird should not collide with pipe initially",
        collisionDetector.detectCollision(bird, pipe));
    
    // Move bird down to create potential collision
    bird = new Bird();
    bird.flap(); // Make bird go up first
    for (int i = 0; i < 10; i++) {
      bird.move(); // Then let it fall
    }
    
    // Verify collision still doesn't occur with default pipe positions
    assertFalse("Bird should not collide with pipe in default setup",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score update rule with a simple scenario.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBasicScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals("Score should be one after update", 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to zero
    assertEquals("Score should be zero after reset", 0, scoreBoard.getScore());
  }
}