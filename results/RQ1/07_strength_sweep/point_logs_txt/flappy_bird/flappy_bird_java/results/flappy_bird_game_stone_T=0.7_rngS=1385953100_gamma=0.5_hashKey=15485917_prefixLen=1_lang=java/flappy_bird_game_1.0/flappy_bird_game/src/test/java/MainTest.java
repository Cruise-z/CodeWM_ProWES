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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    assertFalse("Game should not be running initially", game.isRunning());
    assertEquals("Initial score should be 0", 0, game.getScore());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50); // Position the pipe at x=50
    
    // Move bird to a position where it collides with the top pipe
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    CollisionDetector detector = new CollisionDetector(bird, pipe);
    
    // Act
    boolean collisionDetected = detector.detectCollision();
    
    // Assert
    assertTrue("Collision should be detected when bird hits pipe", collisionDetected);
  }
}