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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - Nothing needed for this test
    Game game = null;

    // Act
    try {
      game = new Game();
      assertNotNull(game, "Game should be instantiated successfully");
    } catch (Exception e) {
      fail("Game instantiation should not throw exception: " + e.getMessage());
    }

    // Assert - Basic sanity check that objects are created properly
    assertNotNull(game.bird, "Bird should be initialized");
    assertNotNull(game.pipe, "Pipe should be initialized");
    assertNotNull(game.collisionDetector, "CollisionDetector should be initialized");
    assertNotNull(game.scoreBoard, "ScoreBoard should be initialized");
  }

  /**
   * Test the collision detection logic with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector detector = new CollisionDetector();

    // Act
    boolean collision = detector.detectCollision(bird, pipe);

    // Assert
    // By default, bird starts at (100, 300) and pipe at (100, ...)
    // The bird should not collide with the pipe at initialization
    assertFalse(collision, "Bird should not collide with pipe at initialization");
  }
}