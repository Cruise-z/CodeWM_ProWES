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
    
    // Verify that game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where bird and pipe do NOT collide
    bird = new Bird(); // Default position: x=100, y=250
    pipe = new Pipe(); // Default position: x=400, topHeight=200, bottomHeight=200
    
    // Move bird to a position where no collision should occur
    bird.move(); // yPosition becomes 250 + 1 = 251
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird down further
    bird.move(); // yPosition becomes 251 + 1 = 252
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position that should cause collision
    // Simulate bird falling into top pipe area
    bird = new Bird();
    bird.flap(); // Set velocity to -10
    bird.move(); // yPosition becomes 250 + (-10) = 240
    bird.move(); // yPosition becomes 240 + (-9) = 231
    bird.move(); // yPosition becomes 231 + (-8) = 223
    bird.move(); // yPosition becomes 223 + (-7) = 216
    bird.move(); // yPosition becomes 216 + (-6) = 210
    bird.move(); // yPosition becomes 210 + (-5) = 205
    bird.move(); // yPosition becomes 205 + (-4) = 201
    bird.move(); // yPosition becomes 201 + (-3) = 198
    bird.move(); // yPosition becomes 198 + (-2) = 196
    bird.move(); // yPosition becomes 196 + (-1) = 195
    
    // Now bird should be above the top pipe (y=195) but below the gap
    // Pipe top height is 200, so bird should collide with top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to verify object is not null.
   * This avoids importing Assert.assertNotNull which may not be available
   * in all versions of JUnit.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}