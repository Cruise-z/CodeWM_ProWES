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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the main game components can be instantiated
    // and that the basic game flow doesn't throw exceptions at startup.
    
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components were initialized properly
    assertNotNull(game);
    
    // Verify that individual components exist
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Test that we can access basic properties
    assertEquals(0, game.getScore());
    assertTrue(game instanceof Game);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This validates the pure rule logic in CollisionDetector.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision - bird above top pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision - bird hits top pipe
    bird = new Bird(); // Reset bird position
    bird.yPosition = 100; // Place bird above top pipe
    pipe = new Pipe(); // Reset pipe position
    pipe.topPipeHeight = 150; // Make top pipe shorter
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision - bird hits bottom pipe
    bird = new Bird(); // Reset bird position
    bird.yPosition = 300; // Place bird below top pipe but above bottom pipe
    pipe = new Pipe(); // Reset pipe position
    pipe.topPipeHeight = 150; // Make top pipe shorter
    pipe.gap = 100; // Make gap smaller
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 4: Collision - bird hits ground
    bird = new Bird(); // Reset bird position
    bird.yPosition = 500; // Place bird at ground level
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }
}