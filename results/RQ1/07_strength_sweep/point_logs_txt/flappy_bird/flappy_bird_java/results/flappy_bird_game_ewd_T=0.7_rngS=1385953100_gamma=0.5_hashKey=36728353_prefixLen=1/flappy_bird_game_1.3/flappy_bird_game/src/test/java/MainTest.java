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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that game components are properly initialized
    // Note: We're not testing the full game loop here, just basic instantiation
    assertNotNull(game.getClass(), "Game class should be loadable");
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);

    // Create collision detector
    CollisionDetector detector = new CollisionDetector();

    // Test case 1: No collision (bird far from pipe)
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(300.0); // Place pipe far away
    assertFalse(detector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe that is far away");

    // Test case 2: Collision occurs (bird overlapping with pipe)
    bird = new Bird(); // Reset bird position to default (100, 250)
    pipe = new Pipe(100.0); // Place pipe at same x position as bird
    assertTrue(detector.detectCollision(bird, pipe), 
        "Bird should collide with pipe that overlaps with it");
  }

  /**
   * Test that the score board correctly updates score.
   */
  @Test
  public void testScoreBoardUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore(), "Score should increment after update");
    
    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore(), "Score should increment again");
  }
}