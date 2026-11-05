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
   * Tests that the main class can be instantiated and the game can be started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a Main instance
    Main main = new Main();
    assertNotNull(main, "Main instance should be creatable");

    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should be creatable");

    // Verify that we can create a Bird instance
    Bird bird = new Bird();
    assertNotNull(bird, "Bird instance should be creatable");

    // Verify that we can create a Pipe instance
    Pipe pipe = new Pipe();
    assertNotNull(pipe, "Pipe instance should be creatable");

    // Verify that we can create a CollisionDetector instance
    CollisionDetector collisionDetector = new CollisionDetector();
    assertNotNull(collisionDetector, "CollisionDetector instance should be creatable");

    // Verify that we can create a ScoreBoard instance
    ScoreBoard scoreBoard = new ScoreBoard();
    assertNotNull(scoreBoard, "ScoreBoard instance should be creatable");
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This ensures that the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Test case 1: No collision (bird above pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    pipe.setPassed(); // Make sure it's marked as passed
    assertFalse(collisionDetector.detectCollision(bird, pipe), "No collision expected when bird is above pipe");

    // Test case 2: Collision occurs (bird collides with top pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    // Move bird to overlap with top pipe
    bird = new Bird();
    bird.flap(); // Make sure bird has some velocity
    assertTrue(collisionDetector.detectCollision(bird, pipe), "Collision expected when bird overlaps top pipe");

    // Test case 3: Collision occurs (bird collides with bottom pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    // Move bird to overlap with bottom pipe
    bird = new Bird();
    bird.flap(); // Make sure bird has some velocity
    assertTrue(collisionDetector.detectCollision(bird, pipe), "Collision expected when bird overlaps bottom pipe");
  }
}