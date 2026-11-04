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
   * Tests that the main class can be instantiated and the game can be started
   * without throwing exceptions. This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game
    // can be started without throwing exceptions. It's a smoke test for
    // basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call startGame() here because it would run
      // an infinite loop. Instead, we verify the objects are created properly.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This test focuses on the pure rule logic without environment dependencies.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Move the bird to a position where it should not collide with the pipe
    // Place bird at a position far away from the pipe
    bird.move(); // Move once to get some initial velocity
    assertEquals(100, bird.getXPosition()); // Default x position
    assertEquals(250, bird.getYPosition()); // Default y position
    
    // Generate a pipe at default positions
    pipe.generate(600); // Using default screen height
    assertEquals(400, pipe.getXPosition()); // Default x position
    assertEquals(200, pipe.getTopPipeHeight()); // Default top pipe height
    assertEquals(200, pipe.getBottomPipeHeight()); // Default bottom pipe height

    // Verify no collision when bird is far from pipe
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Move the bird closer to the pipe to trigger potential collision
    // Move bird rightward to overlap with pipe's x-position
    for (int i = 0; i < 20; i++) {
      bird.move();
    }
    assertTrue(bird.getXPosition() > 150); // Bird should have moved right
    assertTrue(bird.getYPosition() > 200); // Bird should have fallen due to gravity
    
    // Even with bird moved, no collision expected since they are vertically apart
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Move the bird up to potentially overlap with pipe
    // Reset bird position
    bird = new Bird(); // Reset bird to default position
    assertEquals(250, bird.getYPosition()); // Reset bird y position
    
    // Move bird upward manually
    bird.flap(); // Make bird go up
    bird.move(); // Apply physics to get bird higher
    assertTrue(bird.getYPosition() < 250); // Bird should be above default position now
    
    // Even if bird is high enough to potentially overlap, 
    // with current default pipe setup, there should be no collision yet
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }
}