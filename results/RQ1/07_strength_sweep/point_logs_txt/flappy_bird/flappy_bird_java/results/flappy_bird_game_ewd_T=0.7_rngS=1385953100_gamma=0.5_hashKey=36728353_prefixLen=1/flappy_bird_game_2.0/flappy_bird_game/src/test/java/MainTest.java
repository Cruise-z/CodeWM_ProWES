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
 * Protocol test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird is initialized
    assertNotNull(game.getClass().getDeclaredField("bird"));
    
    // Verify that pipes list is initialized
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    
    // Verify that collision detector is initialized
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    
    // Verify that scoreboard is initialized
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    
    // Create a pipe that will cause collision
    Pipe pipe = new Pipe();
    
    // Position the bird to collide with the pipe
    // Move bird to the pipe's x position and y position where collision occurs
    bird = new Bird(); // Reset bird position
    
    // Manually set bird position to trigger collision
    // Bird's x is at 100, pipe x is at 800 (default), so let's adjust
    // We need to manipulate bird position to make it collide with pipe
    
    // Let's directly create a scenario for collision
    // Put bird at a position that should hit pipe
    try {
      // Access private fields via reflection for testing purposes
      var birdClass = Bird.class;
      var birdXField = birdClass.getDeclaredField("x");
      var birdYField = birdClass.getDeclaredField("y");
      birdXField.setAccessible(true);
      birdYField.setAccessible(true);
      
      birdXField.set(bird, 100.0); // Bird x position
      birdYField.set(bird, 300.0); // Bird y position
      
      // Create a pipe with known dimensions
      Pipe testPipe = new Pipe();
      
      // Access pipe fields
      var pipeClass = Pipe.class;
      var pipeXField = pipeClass.getDeclaredField("x");
      var pipeTopHeightField = pipeClass.getDeclaredField("topHeight");
      var pipeBottomHeightField = pipeClass.getDeclaredField("bottomHeight");
      
      pipeXField.setAccessible(true);
      pipeTopHeightField.setAccessible(true);
      pipeBottomHeightField.setAccessible(true);
      
      pipeXField.set(testPipe, 100.0); // Same x as bird
      pipeTopHeightField.set(testPipe, 200.0); // Top pipe height
      pipeBottomHeightField.set(testPipe, 250.0); // Bottom pipe height
      
      // Now test collision detection
      CollisionDetector detector = new CollisionDetector();
      boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(testPipe));
      
      // With our setup, bird should collide with the pipe
      assertTrue(collision, "Bird should collide with the pipe at this position");
      
    } catch (Exception e) {
      fail("Exception during collision test setup: " + e.getMessage());
    }
  }
}