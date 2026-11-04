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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game starts in a non-running state
    assertFalse("Game should not be running initially", game.isRunning());
    
    // Verify that the bird and pipe are properly initialized
    assertEquals("Initial bird Y position should be 250.0", 250.0, game.getBirdYPosition(), 0.0);
    assertEquals("Initial pipe X position should be 400.0", 400.0, game.getPipeXPosition(), 0.0);
    
    // Verify that the score starts at zero
    assertEquals("Initial score should be 0", 0, game.getScore());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird at a known position
    Bird bird = new Bird();
    bird.setYPosition(200.0); // Position the bird
    
    // Create a pipe at a known position that will collide with the bird
    Pipe pipe = new Pipe(0.0); // Position the pipe at x=0
    pipe.generate(); // Generate pipe heights
    
    // Create a collision detector with the bird and pipe
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Verify that collision is detected when bird and pipe overlap
    assertTrue("Collision should be detected when bird and pipe overlap",
        collisionDetector.detectCollision());
  }
}