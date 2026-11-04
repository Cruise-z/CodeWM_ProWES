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
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components were properly initialized
    assertNotNull(game);
    
    // Call startGame once - this should not throw any exceptions
    assertDoesNotThrow(() -> game.startGame());
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * Verifies that collision is detected when bird hits the top pipe.
   */
  @Test
  public void testCollisionDetectionTopPipe() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position bird to hit the top pipe
    // Set bird position to be within pipe's horizontal bounds but above the top pipe
    bird = new Bird(); // Reset bird position
    bird = new Bird() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getYPosition() { return 100; } // Bird is above top pipe
    };
    
    // Set pipe with known values to ensure collision
    pipe = new Pipe() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getTopPipeHeight() { return 150; } // Top pipe ends at y=150
      @Override
      public int getBottomPipeHeight() { return 200; }
      @Override
      public int getGapSize() { return 100; }
    };
    
    // Check collision - should be true since bird is above the top pipe
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with top pipe when positioned above it");
  }

  /**
   * Test the core collision detection rule with a scenario where no collision occurs.
   * Verifies that no collision is detected when bird passes through the gap.
   */
  @Test
  public void testNoCollisionWhenPassingThroughGap() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position bird to pass through the gap
    // Set bird position to be within pipe's horizontal bounds but in the gap
    bird = new Bird() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getYPosition() { return 250; } // Bird is in the middle of the gap
    };
    
    // Set pipe with known values to ensure no collision
    pipe = new Pipe() {
      @Override
      public int getXPosition() { return 100; }
      @Override
      public int getTopPipeHeight() { return 150; } // Top pipe ends at y=150
      @Override
      public int getBottomPipeHeight() { return 200; }
      @Override
      public int getGapSize() { return 100; } // Gap from y=150 to y=250
    };
    
    // Check collision - should be false since bird is in the gap
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(collision, "Bird should not collide when passing through the gap");
  }
}