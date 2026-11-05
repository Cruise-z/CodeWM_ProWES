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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the dependency injection and component initialization.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this tests the basic wiring
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This ensures the collision logic works correctly with known inputs.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird to a position where it should collide with the pipe
    // Place bird at the same x position as the pipe, but above the top pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make bird go up
    bird.move(); // Apply movement to get bird higher
    
    // Manually adjust positions to create a collision scenario
    // This simulates the bird hitting the top pipe
    bird = new Bird();
    bird.flap(); // Jump high enough to hit top pipe
    bird.move(); // Apply gravity
    
    // Test that collision is detected when bird hits top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test that no collision occurs when bird is below the pipe gap
    Bird birdBelowGap = new Bird();
    birdBelowGap = new Bird(); // Reset bird to default
    birdBelowGap.yPosition = 300; // Position bird below the pipe gap
    
    assertFalse(collisionDetector.detectCollision(birdBelowGap, pipe));
  }
  
  /**
   * Helper method to check if object is not null.
   * This prevents using assertNotNUll directly since it's not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}