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
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be created without throwing exceptions
    assertNotNull(game);
    
    // Verify that all components are properly initialized
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird(100, 200, 0.5, -8.0);
    
    // Create a pipe with a gap that the bird will hit
    Pipe pipe = new Pipe(100, 150, 3, 60, 300);
    
    // Manually set pipe heights to create a collision scenario
    pipe.topPipeHeight = 100;
    pipe.bottomPipeHeight = 150;
    
    // Set up collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify collision detection works correctly
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Bird should collide with the top pipe
    assertTrue(collision);
    
    // Create a bird that should not collide
    Bird safeBird = new Bird(100, 300, 0.5, -8.0);
    
    // Verify no collision when bird is outside pipe boundaries
    boolean noCollision = collisionDetector.detectCollision(safeBird, pipe);
    assertFalse(noCollision);
  }

  /**
   * Helper method to check if object is not null.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}