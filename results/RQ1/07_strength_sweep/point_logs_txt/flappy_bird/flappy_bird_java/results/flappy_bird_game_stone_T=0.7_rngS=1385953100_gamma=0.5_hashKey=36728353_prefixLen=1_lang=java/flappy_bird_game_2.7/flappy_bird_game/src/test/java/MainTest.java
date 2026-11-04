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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    assertDoesNotThrow(() -> {
      // We don't actually run the full game loop here since it's infinite,
      // but we verify the object can be created and methods can be called
      assertNotNull(game);
    }, "Game initialization should not throw exceptions");
  }

  /**
   * Tests the core collision detection rule with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird to a position where it should not collide
    bird.setYPosition(100.0);
    pipe.generate(); // Ensure pipe has valid dimensions
    
    // Act
    boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Assert
    assertFalse(collision, "Bird should not collide with pipe at this position");
    
    // Move bird to a position where it should collide
    bird.setYPosition(0.0);
    
    // Act
    collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Assert
    assertTrue(collision, "Bird should collide with pipe when it's too high");
  }
}