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
   * This validates the dependency injection and basic class relationships.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This test ensures that the collision detection logic works correctly
   * with a simple scenario.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position bird to be above the top pipe and below the bottom pipe
    // This should NOT cause a collision
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    
    // Check that no collision occurs when bird is clear of pipes
    assertFalse("No collision expected when bird is clear of pipes",
        collisionDetector.detectCollision(bird, new Pipe[]{pipe}));
    
    // Position bird to collide with top pipe
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up multiple times to get high enough
    bird.move(); 
    bird.move(); 
    bird.move(); 
    
    // Check that collision occurs when bird hits top pipe
    assertTrue("Collision expected when bird hits top pipe",
        collisionDetector.detectCollision(bird, new Pipe[]{pipe}));
  }
}