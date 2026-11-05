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
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this tests the basic wiring
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertTrue("Game should be running initially", game.isRunning());
    
    // Verify that game components are properly initialized
    assertNotNull("Bird should be initialized", game.getBird());
    assertNotNull("Pipe should be initialized", game.getPipe());
    assertNotNull("CollisionDetector should be initialized", game.getCollisionDetector());
    assertNotNull("ScoreBoard should be initialized", game.getScoreBoard());
    
    // Test that the game can be started without exceptions
    game.startGame();
    
    // After starting, game should still be running
    assertTrue("Game should still be running after start", game.isRunning());
  }

  /**
   * Test one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above top pipe)
    bird = new Bird();
    bird.move(); // Move bird down
    assertFalse("No collision expected when bird is above pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird();
    bird.move(); // Move bird down
    // Manually adjust bird position to be near top pipe
    bird.setYPosition(0); // Position bird at top
    assertTrue("Collision expected when bird hits top pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird();
    // Adjust bird to hit bottom pipe
    bird.setYPosition(500); // Position bird at bottom
    assertTrue("Collision expected when bird hits bottom pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 4: Collision with ground
    bird = new Bird();
    bird.setYPosition(-10); // Position bird above ground
    assertTrue("Collision expected when bird hits ground", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 5: Collision with ceiling
    bird = new Bird();
    bird.setYPosition(610); // Position bird below ceiling
    assertTrue("Collision expected when bird hits ceiling", 
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids needing to import additional libraries for simple assertions.
   */
  private void assertNotNull(String message, Object obj) {
    if (obj == null) {
      throw new AssertionError(message);
    }
  }
}