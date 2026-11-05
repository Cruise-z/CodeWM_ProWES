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
    
    // Verify bird exists and has correct properties
    Bird bird = game.getBirdForTesting(); // Using a getter that should exist in Game
    assertNotNull(bird, "Bird should not be null");
    
    // Verify pipes list is initialized
    assertEquals(0, game.getPipesForTesting().size(), "Pipes list should start empty");
    
    // Verify collision detector exists
    CollisionDetector collisionDetector = game.getCollisionDetectorForTesting();
    assertNotNull(collisionDetector, "CollisionDetector should not be null");
    
    // Verify scoreboard exists
    ScoreBoard scoreBoard = game.getScoreBoardForTesting();
    assertNotNull(scoreBoard, "ScoreBoard should not be null");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates one small core rule.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at a known position
    Bird bird = new Bird();
    
    // Verify initial position and velocity
    assertEquals(250.0, bird.getY(), 0.001, "Initial Y position should be 250.0");
    assertEquals(0.0, bird.getVelocity(), 0.001, "Initial velocity should be 0.0");
    
    // Move the bird once
    bird.move();
    
    // After one move, velocity should increase due to gravity
    assertEquals(0.5, bird.getVelocity(), 0.001, "Velocity should increase by gravity (0.5)");
    assertEquals(250.5, bird.getY(), 0.001, "Y position should increase by velocity");
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(-8.0, bird.getVelocity(), 0.001, "Flap should set velocity to -8.0");
    assertEquals(250.5, bird.getY(), 0.001, "Y position should remain the same after flap");
    
    // Move again after flapping
    bird.move();
    
    // Velocity should decrease (become less negative) due to gravity
    assertEquals(-7.5, bird.getVelocity(), 0.001, "Velocity should increase by gravity after flap");
    assertEquals(243.0, bird.getY(), 0.001, "Y position should decrease by updated velocity");
  }
  
  /**
   * Tests that the collision detector works for boundary conditions.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    CollisionDetector detector = new CollisionDetector();
    Bird bird = new Bird();
    
    // Test bird hitting the ground
    bird.setY(500); // Place bird at ground level
    assertTrue(detector.detectBoundaryCollision(bird, 500), 
               "Bird at ground should trigger boundary collision");
    
    // Test bird hitting the ceiling
    bird.setY(-10); // Place bird above ceiling
    assertTrue(detector.detectBoundaryCollision(bird, 500), 
               "Bird above ceiling should trigger boundary collision");
    
    // Test bird within bounds
    bird.setY(250); // Place bird in middle
    assertFalse(detector.detectBoundaryCollision(bird, 500), 
                "Bird in middle should not trigger boundary collision");
  }
}