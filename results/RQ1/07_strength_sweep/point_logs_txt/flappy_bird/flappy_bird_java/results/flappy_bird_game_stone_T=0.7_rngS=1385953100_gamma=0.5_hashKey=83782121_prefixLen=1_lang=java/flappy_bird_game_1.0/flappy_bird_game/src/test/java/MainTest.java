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
    assertNotNull(game);
    
    // Test that we can call flap without issues
    game.flap();
    
    // Test that we can get initial score
    int initialScore = game.getScore();
    assertEquals(0, initialScore);
  }

  /**
   * Test a small core rule: collision detection between bird and pipe.
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision - bird above top pipe
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Move bird down
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision - bird collides with top pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make bird go up
    bird.flap(); // Make bird go up more
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision - bird hits ground
    bird = new Bird(); // Reset bird to default position
    // Move bird down enough to hit ground
    for (int i = 0; i < 50; i++) {
      bird.move();
    }
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Helper method to verify object is not null.
   * This avoids importing Assert.assertNotNull which might not be available in all versions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}