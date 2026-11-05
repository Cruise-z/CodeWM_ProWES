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
 * Protocol test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify the game can be created without exceptions
    assertNotNull(game);
    
    // Verify initial state
    assertFalse(game.isGameOver());
    assertEquals(0, game.getScore());
    
    // Verify game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
  }

  /**
   * Test one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird(100, 250, 0.5, -8.0);
    Pipe pipe = new Pipe(150, 150, 3, 60, 300);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird collides with top pipe
    bird = new Bird(100, 100, 0.5, -8.0); // Bird positioned to hit top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird collides with bottom pipe
    bird = new Bird(100, 300, 0.5, -8.0); // Bird positioned to hit bottom pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: No collision
    bird = new Bird(100, 200, 0.5, -8.0); // Bird positioned safely between pipes
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }
  
  /**
   * Helper method to check if object is not null.
   * This is a workaround since assertNonNull is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}