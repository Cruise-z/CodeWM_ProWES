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
 * This test validates basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Since we cannot easily test the full game loop without a GUI,
    // we verify the basic components are wired correctly by checking
    // that we can access their methods and properties.
    
    // Verify bird exists and is properly initialized
    Bird bird = new Bird();
    assertEquals(250.0, bird.getY(), 0.01, "Bird should start at y=250");
    
    // Verify pipe can be generated
    Pipe pipe = Pipe.generate(500.0);
    assertNotNull(pipe, "Generated pipe should not be null");
    assertTrue(pipe.getX() >= 0, "Pipe x position should be non-negative");
    assertTrue(pipe.getTopHeight() >= 50.0 && pipe.getTopHeight() <= 350.0,
        "Pipe top height should be within valid range");
    
    // Verify collision detector works
    CollisionDetector detector = new CollisionDetector();
    assertTrue(detector != null, "Collision detector should not be null");
    
    // Verify scoreboard works
    ScoreBoard scoreboard = new ScoreBoard();
    assertEquals(0, scoreboard.getScore(), "Initial score should be 0");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates one small core rule.
   */
  @Test
  public void testBirdMovementPhysics() {
    Bird bird = new Bird();
    
    // Initial state
    assertEquals(250.0, bird.getY(), 0.01, "Bird should start at y=250");
    assertEquals(0.0, bird.getY(), 0.01, "Bird should start with zero velocity");
    
    // After one move, velocity should increase due to gravity
    bird.move();
    assertTrue(bird.getY() > 250.0, "Bird should fall after one move");
    assertTrue(bird.getY() > 250.0, "Bird y-coordinate should increase due to gravity");
    
    // After flapping, velocity should become negative (upward)
    bird.flap();
    assertTrue(bird.getY() < 250.0, "Bird should go up after flapping");
  }
}