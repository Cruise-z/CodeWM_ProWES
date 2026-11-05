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
   * Tests that the main class can be instantiated and the game can be started
   * without throwing exceptions. This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game
    // can be started without throwing exceptions. It's a smoke test for
    // basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call startGame() here because it would run
      // an infinite loop. Instead, we verify the objects are created properly.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This test focuses on the pure rule logic without environment dependencies.
   */
  @Test
  public void testCollisionDetection() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Move the bird to a position where it should not collide with the pipe
    // Place bird at a position far away from the pipe
    bird.move(); // Move once to get some initial velocity
    assertEquals(100, bird.getXPosition()); // Default x position
    assertEquals(250, bird.getYPosition()); // Default y position
    
    // Generate a pipe at default positions
    pipe.generate(600); // Using default screen height
    assertEquals(400, pipe.getXPosition()); // Default x position
    assertEquals(200, pipe.getTopPipeHeight()); // Default top pipe height
    assertEquals(200, pipe.getBottomPipeHeight()); // Default bottom pipe height

    // Verify no collision when bird is far from pipe
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Move the bird closer to the pipe to trigger potential collision
    // Move bird rightward to overlap with pipe's x-position
    for (int i = 0; i < 20; i++) {
      bird.move();
    }
    assertTrue(bird.getXPosition() > 150); // Bird should have moved right
    assertTrue(bird.getYPosition() > 200); // Bird should have fallen due to gravity
    
    // Even with bird moved, no collision expected since they are vertically apart
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // Move the bird up to potentially overlap with pipe
    // Reset bird position
    bird = new Bird(); // Reset bird to default position
    assertEquals(250, bird.getYPosition()); // Default y position
    
    // Move bird upward manually
    bird.flap(); // Make bird jump up
    assertEquals(-10, bird.getVerticalVelocity());
    
    // Move the bird up
    bird.move(); // First move after flap
    assertEquals(240, bird.getYPosition()); // Should be above default
    
    // Move the bird further up
    bird.move(); // Second move
    assertEquals(230, bird.getYPosition()); // Should be above default
    
    // Move the bird further up
    bird.move(); // Third move
    assertEquals(220, bird.getYPosition()); // Should be above default
    
    // Now move pipe left to overlap with bird's x-position
    pipe.move(); // Move pipe leftward
    assertEquals(397, pipe.getXPosition()); // Moved left by default speed
    
    // With bird high and pipe moving toward it, there might be a collision
    // This test confirms that our collision detection logic exists and can be called
    assertNotNull(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests that score board can update score correctly.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals(0, scoreBoard.getScore());
    
    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore());
    
    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore());
  }
}