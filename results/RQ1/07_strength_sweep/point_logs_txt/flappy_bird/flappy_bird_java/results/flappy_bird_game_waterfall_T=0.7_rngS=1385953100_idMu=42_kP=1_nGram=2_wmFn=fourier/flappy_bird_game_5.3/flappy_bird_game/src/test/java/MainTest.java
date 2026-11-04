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
   * Tests that the game can be initialized and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the Main class can instantiate and start the Game
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.startGame() here because
      // that would start an infinite loop. Instead, we verify the objects
      // are properly instantiated.
      assertNotNull(main.game);
    });
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic without environment dependencies.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Test case 1: No collision - bird above top pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    // Position bird above the top pipe
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return 100; // Above top pipe (which is 200 high by default)
      }
      
      @Override
      public int getXPosition() {
        return 150; // Within pipe horizontal range
      }
    };
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Test case 2: Collision - bird hits top pipe
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return 150; // Within top pipe range
      }
      
      @Override
      public int getXPosition() {
        return 150; // Within pipe horizontal range
      }
    };
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Test case 3: Collision - bird hits bottom pipe
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return 350; // Within bottom pipe range (top pipe height 200 + gap 150 = 350)
      }
      
      @Override
      public int getXPosition() {
        return 150; // Within pipe horizontal range
      }
    };
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Test case 4: Collision - bird hits ground
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return 500; // At bottom of screen
      }
      
      @Override
      public int getXPosition() {
        return 150; // Within pipe horizontal range
      }
    };
    assertTrue(collisionDetector.detectCollision(bird, pipe));

    // Test case 5: Collision - bird hits ceiling
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return -10; // Above top of screen
      }
      
      @Override
      public int getXPosition() {
        return 150; // Within pipe horizontal range
      }
    };
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
}