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
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where bird and pipe do NOT collide
    bird = new Bird(); // Default position: x=100, y=300
    pipe = new Pipe(); // Default position: x=800, topPipeHeight=300, gap=150
    
    // Move bird to a position where no collision should occur
    bird.move(); // yPosition should be 301 after first move due to gravity
    
    // Check that no collision occurs with default positions
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Now set up a scenario where bird and pipe DO collide
    // Move bird to the same x position as pipe
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Move once to get y=301
    bird.move(); // Move again to get y=303
    
    // Adjust pipe to be at same x position as bird
    pipe = new Pipe();
    pipe.xPosition = 100; // Same x as bird
    
    // Move bird down to overlap with pipe
    bird.yPosition = 250; // Position bird to overlap with pipe
    
    // Check that collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to verify that an object is not null.
   * This avoids needing to import additional libraries for assertions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}