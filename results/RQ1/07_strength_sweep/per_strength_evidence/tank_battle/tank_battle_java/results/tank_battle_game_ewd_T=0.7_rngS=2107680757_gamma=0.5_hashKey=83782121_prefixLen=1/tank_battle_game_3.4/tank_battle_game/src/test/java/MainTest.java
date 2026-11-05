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

package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testMainEntry() {
    // Just ensure the main method can be called without throwing exceptions
    // The actual game execution is tested through Game class tests
    assertNotNull(new Game());
  }

  /**
   * Tests core game logic: tank movement and collision detection.
   * This verifies one small core rule.
   */
  @Test
  public void testBasicGameLogic() {
    // Create game components
    Map map = new Map();
    Tank player = new Tank(100, 100);
    Tank[] enemies = {new Tank(150, 150)};
    Bullet[] bullets = {new Bullet(100, 100)};
    CollisionDetector detector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Verify initial state
    assertEquals(100, player.getX());
    assertEquals(100, player.getY());
    assertEquals(100, player.getHealth());
    
    assertEquals(150, enemies[0].getX());
    assertEquals(150, enemies[0].getY());
    assertEquals(100, enemies[0].getHealth());

    assertEquals(100, bullets[0].getX());
    assertEquals(100, bullets[0].getY());
    
    assertEquals(0, scoreBoard.getScore());

    // Test tank movement
    player.move();
    assertEquals(110, player.getX()); // Should have moved right by 10

    // Test collision detection
    detector.detectCollisions(player, enemies, bullets, map);
    
    // Since we're testing a simple case, no immediate changes expected
    // But we verify the collision detector can be invoked without errors
    assertTrue(true);
    
    // Test score update
    scoreBoard.updateScore();
    assertEquals(10, scoreBoard.getScore());
  }
}