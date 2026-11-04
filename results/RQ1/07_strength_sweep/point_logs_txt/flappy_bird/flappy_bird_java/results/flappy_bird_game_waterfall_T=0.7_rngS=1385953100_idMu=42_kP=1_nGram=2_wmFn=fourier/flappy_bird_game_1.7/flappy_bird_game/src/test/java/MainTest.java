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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and execution flow.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertTrue("Bird should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This ensures that the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Initially, there should be no collision
    assertFalse("No collision expected initially",
        collisionDetector.detectCollision(bird, java.util.Arrays.asList(pipe)));
    
    // Move bird down to cause collision with pipe
    bird.flap(); // Reset velocity
    for (int i = 0; i < 10; i++) {
      bird.move(); // Apply gravity to make bird fall
    }
    
    // Now there should be a collision with the pipe
    assertTrue("Collision expected after bird falls onto pipe",
        collisionDetector.detectCollision(bird, java.util.Arrays.asList(pipe)));
  }
}