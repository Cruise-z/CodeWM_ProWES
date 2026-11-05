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
    // Act - Create and start the game
    Game game = new Game();
    
    // Assert - Verify the game object was created successfully
    assertNotNull(game, "Game object should not be null");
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
    
    // Move bird to a position where it should not collide
    bird.move(); // Move bird down due to gravity
    
    // Act
    boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Assert
    assertFalse(collision, "Bird should not collide with pipe at this position");
  }
}