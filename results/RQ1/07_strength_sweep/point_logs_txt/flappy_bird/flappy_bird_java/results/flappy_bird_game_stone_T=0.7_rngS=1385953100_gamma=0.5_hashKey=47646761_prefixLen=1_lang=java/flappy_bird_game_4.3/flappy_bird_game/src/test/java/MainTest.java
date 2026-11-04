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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify that the components exist and are accessible
    Bird bird = game.getClass().getDeclaredField("bird").get(game);
    Pipe pipe = game.getClass().getDeclaredField("pipe").get(game);
    CollisionDetector collisionDetector = game.getClass().getDeclaredField("collisionDetector").get(game);
    ScoreBoard scoreBoard = game.getClass().getDeclaredField("scoreBoard").get(game);
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This focuses on verifying a pure rule implementation.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of the components involved in collision detection
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Test case 1: Bird collides with top pipe
    bird.setY(0); // Place bird at top of screen
    pipe.setTopHeight(50); // Make top pipe very short
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
              "Bird should collide with top pipe");

    // Test case 2: Bird collides with bottom pipe
    bird.setY(300); // Place bird below top pipe
    pipe.setTopHeight(100); // Make top pipe small
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
              "Bird should collide with bottom pipe");

    // Test case 3: Bird does not collide with pipe
    bird.setY(100); // Place bird above top pipe
    pipe.setTopHeight(150); // Make top pipe high enough
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
               "Bird should not collide with pipe");

    // Test case 4: Bird hits ground
    bird.setY(500); // Place bird at ground level
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
              "Bird should collide with ground");
  }
}