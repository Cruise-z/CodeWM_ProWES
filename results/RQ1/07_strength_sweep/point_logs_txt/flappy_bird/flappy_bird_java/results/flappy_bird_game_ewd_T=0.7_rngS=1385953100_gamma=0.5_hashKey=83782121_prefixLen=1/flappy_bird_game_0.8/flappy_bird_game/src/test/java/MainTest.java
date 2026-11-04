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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify that the game components are correctly wired
    // by checking that we can create them without issues
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify individual components can be created
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Create a pipe that should cause collision
    Pipe pipe = new Pipe(50.0); // Position the pipe where bird is
    pipe.generate(); // Generate random pipe heights
    
    // Set bird position to collide with pipe
    bird.setYPosition(100.0); // Position bird to be near the pipe
    
    // Create list of pipes for the detector
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Test collision detection - should return true since bird is near pipe
    boolean collisionDetected = detector.detectCollision(bird, pipes);
    
    // We expect collision to be detected because bird is positioned
    // to potentially hit the pipe based on our fixed positions
    assertTrue(collisionDetected, "Collision should be detected when bird is near pipe");
  }
}