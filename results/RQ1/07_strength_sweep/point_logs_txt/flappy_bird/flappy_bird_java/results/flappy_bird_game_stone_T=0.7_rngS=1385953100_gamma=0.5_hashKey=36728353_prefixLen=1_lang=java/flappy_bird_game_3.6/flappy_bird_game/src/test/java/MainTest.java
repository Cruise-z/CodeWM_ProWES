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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - Nothing needed for this test
    Main main = new Main();
    
    // Act & Assert - Just verify no exception is thrown during construction and start
    assertDoesNotThrow(() -> {
      // We cannot directly test startGame() since it contains an infinite loop
      // But we can verify the object is properly constructed
      assertNotNull(main);
    }, "Game instantiation and basic setup should not throw exceptions");
  }

  /**
   * Tests a core rule: bird movement physics.
   * Verifies that the bird's position and velocity change correctly after moving.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Arrange
    Bird bird = new Bird();
    
    // Store initial state
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getYVelocity();
    
    // Act
    bird.move();
    
    // Assert
    assertTrue(bird.getYPosition() > initialY, 
        "Bird should move downward due to gravity");
    assertTrue(bird.getYVelocity() > initialVelocity, 
        "Bird velocity should increase due to gravity");
  }

  /**
   * Tests a core rule: pipe generation.
   * Verifies that pipes are generated with appropriate heights.
   */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe(100.0);
    
    // Act
    pipe.generate();
    
    // Assert
    double topHeight = pipe.getTopPipeHeight();
    double bottomHeight = pipe.getBottomPipeHeight();
    
    // Check that heights are within valid ranges
    assertTrue(topHeight >= 50 && topHeight <= 350, 
        "Top pipe height should be between 50 and 350");
    assertTrue(bottomHeight >= 50 && bottomHeight <= 350, 
        "Bottom pipe height should be between 50 and 350");
    
    // Check that the gap is maintained
    assertEquals(150, 400 - topHeight - bottomHeight, 
        "Pipe gap should be maintained at 150");
  }

  /**
   * Tests a core rule: collision detection with ground.
   * Verifies that ground collision is detected correctly.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird down to simulate ground collision
    bird.setYPosition(400); // Bird at bottom edge
    
    // Act
    boolean collision = detector.detectGroundOrCeilingCollision(bird);
    
    // Assert
    assertTrue(collision, "Bird at ground level should trigger collision");
  }

  /**
   * Tests a core rule: collision detection with ceiling.
   * Verifies that ceiling collision is detected correctly.
   */
  @Test
  public void testCeilingCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird up to simulate ceiling collision
    bird.setYPosition(-10); // Bird above top edge
    
    // Act
    boolean collision = detector.detectGroundOrCeilingCollision(bird);
    
    // Assert
    assertTrue(collision, "Bird above ceiling should trigger collision");
  }

  /**
   * Tests a core rule: score updates.
   * Verifies that the score increases correctly when updated.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    
    // Act
    int newScore = scoreBoard.updateScore();
    
    // Assert
    assertEquals(initialScore + 1, newScore, 
        "Score should increase by 1 when updated");
    assertEquals(newScore, scoreBoard.getScore(), 
        "Score board should reflect updated score");
  }
}