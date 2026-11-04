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
    // Given - No setup needed
    // When - Create a game instance
    Game game = new Game();
    
    // Then - Verify the game was created successfully
    assertNotNull(game);
    assertFalse(game.isGameOver());
    assertFalse(game.isGameStarted());
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Given - Create a bird at a position that should collide with ground
    Bird bird = new Bird();
    bird.flap(); // Make bird move up first
    bird.move(); // Apply gravity
    
    // Move bird down until it hits the ground
    for (int i = 0; i < 200; i++) {
      bird.move();
    }
    
    // Create a pipe that doesn't interfere
    Pipe pipe = new Pipe(100);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // When - Check for collision
    boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Then - Verify collision occurred due to bird hitting the ground
    assertTrue(collision);
  }
}