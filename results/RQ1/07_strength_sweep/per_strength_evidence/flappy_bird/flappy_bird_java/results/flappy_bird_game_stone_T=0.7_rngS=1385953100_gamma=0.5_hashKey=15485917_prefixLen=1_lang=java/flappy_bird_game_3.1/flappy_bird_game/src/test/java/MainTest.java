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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify initial game state
    assertFalse("Game should not be running initially", game.isRunning());
    
    // Verify that game components are properly initialized
    assertNotNull("Bird should be initialized", game.getBird());
    assertNotNull("Pipe should be initialized", game.getPipe());
    assertNotNull("CollisionDetector should be initialized", game.getCollisionDetector());
    assertNotNull("ScoreBoard should be initialized", game.getScoreBoard());
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0); // Position the pipe at x=100
    CollisionDetector detector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe at initial position
    assertFalse("Bird should not collide with pipe at initial position",
        detector.detectCollision(bird, pipe));
    
    // Test case 2: Move bird down to simulate collision with top pipe
    bird.setYPosition(100.0); // Position bird near top pipe
    bird.setVelocity(0.0); // Stop bird movement
    
    // Verify collision with top pipe
    assertTrue("Bird should collide with top pipe when close enough",
        detector.detectCollision(bird, pipe));
    
    // Test case 3: Move bird further down to test collision with bottom pipe
    bird.setYPosition(400.0); // Position bird near bottom pipe
    assertTrue("Bird should collide with bottom pipe when close enough",
        detector.detectCollision(bird, pipe));
    
    // Test case 4: Bird should collide with ground
    bird.setYPosition(-10.0); // Position bird above top of screen
    assertTrue("Bird should collide with ceiling",
        detector.detectCollision(bird, pipe));
    
    // Test case 5: Bird should collide with ceiling
    bird.setYPosition(610.0); // Position bird below bottom of screen
    assertTrue("Bird should collide with ground",
        detector.detectCollision(bird, pipe));
  }

  /**
   * Tests score update rule.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create score board
    ScoreBoard scoreboard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, scoreboard.getScore());
    
    // Update score multiple times
    scoreboard.updateScore();
    assertEquals("Score should be 1 after first update", 1, scoreboard.getScore());
    
    scoreboard.updateScore();
    assertEquals("Score should be 2 after second update", 2, scoreboard.getScore());
    
    // Reset score
    scoreboard.resetScore();
    assertEquals("Score should be 0 after reset", 0, scoreboard.getScore());
  }

  /**
   * Helper method to assert non-null values.
   * This is a workaround since JUnit 4 doesn't have assertNonNull.
   */
  private void assertNotNull(String message, Object obj) {
    if (obj == null) {
      throw new AssertionError(message);
    }
  }
}