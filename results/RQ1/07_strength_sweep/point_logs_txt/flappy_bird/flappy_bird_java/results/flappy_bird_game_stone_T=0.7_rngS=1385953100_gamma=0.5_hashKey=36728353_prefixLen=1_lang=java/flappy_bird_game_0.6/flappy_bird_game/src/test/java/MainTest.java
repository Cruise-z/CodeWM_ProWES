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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    
    // Test that we can access the score (should be 0 initially)
    assertEquals(0, game.getScore());
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testCollisionDetectionWithGroundHit() {
    // Create game components
    Game game = new Game();
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird down to hit the ground (y=400) - bird radius is 15
    // So when bird y position is 385 or less, it should hit the ground
    bird.flap(); // Make sure bird has some velocity
    for (int i = 0; i < 10; i++) {
      bird.move(); // Apply gravity
    }
    
    // Check collision - bird should hit the ground
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests the core scoring rule with a simple scenario.
   * Verifies that score increments when bird passes a pipe.
   */
  @Test
  public void testScoreUpdateWhenPassingPipe() {
    // Create game components
    Game game = new Game();
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Initially score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Simulate bird passing the pipe
    // We need to move the bird past the pipe's x position
    // Let's manually adjust the pipe position to make it easier to test
    pipe = new Pipe(); // Create a fresh pipe
    pipe.move(); // Move it once
    
    // Move bird past the pipe
    bird.flap(); // Give bird upward velocity
    for (int i = 0; i < 5; i++) {
      bird.move(); // Apply gravity and movement
    }
    
    // Update score when bird passes the pipe
    if (!pipe.isPassed() && pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
      pipe.setPassed();
      scoreBoard.updateScore();
    }
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This mimics the functionality of Assert.assertNotNull.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}