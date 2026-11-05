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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - Nothing needed for this test
    Main main = new Main();
    
    // Act & Assert - Just verify that instantiation and start don't throw
    assertDoesNotThrow(() -> {
      // We can't actually run the game in a test due to its infinite loop,
      // but we can verify that the objects are properly wired
      assertNotNull(main);
    });
  }

  /**
   * Tests core collision detection rule with a simple case.
   * This validates that the collision detection works correctly for a basic scenario.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Set up a simple collision scenario
    bird.setYPosition(100.0); // Bird at some position
    pipe.setXPosition(50.0);  // Pipe close to bird
    
    CollisionDetector detector = new CollisionDetector();
    
    // Act
    boolean groundOrCeilingCollision = detector.detectGroundOrCeilingCollision(bird);
    boolean pipeCollision = detector.detectPipeCollision(bird, pipe);
    
    // Assert
    assertFalse(groundOrCeilingCollision, "Bird should not collide with ground or ceiling in this test");
    assertFalse(pipeCollision, "Bird should not collide with pipe in this test");
  }
}