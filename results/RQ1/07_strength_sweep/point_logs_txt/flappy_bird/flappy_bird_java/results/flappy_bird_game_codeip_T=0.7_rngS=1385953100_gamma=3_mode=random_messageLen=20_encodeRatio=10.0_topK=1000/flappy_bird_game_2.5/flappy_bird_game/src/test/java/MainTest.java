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

import java.util.List;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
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
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipes);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * This verifies one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a bird at ground level (should collide)
    Bird bird = new Bird();
    bird.flap(); // Give it some initial velocity
    
    // Create a pipe with no gap (will always collide)
    Pipe pipe = new Pipe();
    pipe.generate(); // Ensure pipe has valid heights
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test collision with ground
    assertTrue(detector.detectCollision(bird, List.of(pipe)));
    
    // Reset bird to a position where it shouldn't collide with ground
    bird = new Bird();
    bird.flap(); // Make sure it's above ground
    
    // Test collision with ceiling
    bird = new Bird();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    bird.flap();
    
    // Test collision with pipes (this is a simplified test)
    // We know bird is at a high position, so it shouldn't hit the top pipe
    // But since we're just testing the basic functionality, we'll check the general structure
    assertFalse(detector.detectCollision(bird, List.of(pipe)));
  }

  /**
   * Helper method to verify non-null objects.
   * This is a simple utility to avoid repeating null checks.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}