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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird is not colliding
    bird = new Bird(); // Default position: x=100, y=300
    pipe = new Pipe(); // Default position: x=400, topHeight=200, bottomHeight=200
    
    // Move bird to a position where no collision occurs
    bird.move(); // yPosition becomes 301 (after gravity)
    
    // Verify no collision occurs
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Now set up a scenario where collision occurs
    // Move bird down to collide with top pipe
    bird = new Bird();
    bird.flap(); // Jump up
    bird.flap(); // Jump up again
    bird.flap(); // Jump up again
    
    // Simulate bird falling into top pipe area
    for (int i = 0; i < 10; i++) {
      bird.move();
    }
    
    // Check collision
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing additional libraries just for this test.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}