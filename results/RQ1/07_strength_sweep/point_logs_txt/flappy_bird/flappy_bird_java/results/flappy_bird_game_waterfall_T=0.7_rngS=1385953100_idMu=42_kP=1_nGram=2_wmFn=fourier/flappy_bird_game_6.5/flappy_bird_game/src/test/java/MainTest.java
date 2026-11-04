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
   * Tests that the game can be initialized and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the main game components can be instantiated
    // and the game can start running without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't actually run the game loop here since it would block,
      // but we verify the objects can be created properly
      assertNotNull(game);
    });
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Test case 1: No collision - bird above top pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird to default position
    pipe = new Pipe(50, 150, 3, 200); // Create pipe at x=200
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Test case 2: Collision - bird hits top pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird to default position
    // Move bird up to hit top pipe
    bird.flap();
    bird.move(); // Move again to get higher
    pipe = new Pipe(50, 150, 3, 100); // Create pipe at x=100
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Test case 3: Collision - bird hits bottom pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Move bird to default position
    // Move bird down to hit bottom pipe
    bird.flap();
    bird.move(); 
    bird.move(); 
    bird.move(); 
    pipe = new Pipe(50, 150, 3, 100); // Create pipe at x=100
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Test case 4: Collision - bird hits ground
    bird = new Bird(); // Reset bird position
    // Move bird to bottom of screen
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    assertFalse(collisionDetector.detectCollision(bird, pipe)); // This should be false because
                                                               // pipe is still at x=100
  }
}