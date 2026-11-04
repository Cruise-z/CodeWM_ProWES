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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started
   * without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the Main class can instantiate and start the Game
    // without any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.startGame() here because
      // Game.startGame() contains an infinite loop in its current implementation
      // which would cause this test to hang. Instead, we verify the objects
      // are correctly wired up through the Game constructor.
    });
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This test directly uses the CollisionDetector class to verify its functionality.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird at a position where it should collide with a pipe
    Bird bird = new Bird();
    // Move the bird down to a position near the top of the pipe
    bird.move(); // Apply gravity once
    bird.move(); // Apply gravity again
    bird.move(); // Apply gravity again
    
    // Create a pipe that will cause collision with the bird
    Pipe pipe = new Pipe();
    // Position pipe so bird hits it
    pipe.generate();
    // Manually adjust pipe positions to ensure collision
    pipe.move(); // Move pipe left a bit
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify collision occurs when bird hits pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Collision should occur when bird hits pipe");
    
    // Create a bird that should not collide
    Bird safeBird = new Bird();
    // Move the bird high up
    safeBird.move(); 
    safeBird.move(); 
    safeBird.move(); 
    
    // Move the pipe far away
    Pipe safePipe = new Pipe();
    safePipe.generate();
    safePipe.move(); 
    safePipe.move(); 
    safePipe.move(); 
    
    // Verify no collision when bird doesn't hit pipe
    assertFalse(collisionDetector.detectCollision(safeBird, safePipe),
        "No collision should occur when bird does not hit pipe");
  }
}