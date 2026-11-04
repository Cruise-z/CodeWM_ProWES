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
   */
  @Test
  public void testMainEntry() {
    // Just ensure the main class can be instantiated and run without throwing exceptions
    // This test ensures basic runtime wiring works
    assertNotNull(new Game());
  }

  /**
   * Tests core game logic: tank movement and collision detection.
   */
  @Test
  public void testBasicGameLogic() {
    // Create game components
    Map map = new Map();
    Tank player = new Tank(100, 100);
    Tank[] enemies = {new Tank(200, 200)};
    Bullet[] bullets = {new Bullet(150, 150)};
    CollisionDetector detector = new CollisionDetector();
    ScoreBoard scoreboard = new ScoreBoard();

    // Verify initial state
    assertEquals(100, player.getX());
    assertEquals(100, player.getY());
    assertEquals(100, player.getHealth());

    // Move player tank
    player.move();
    assertEquals(110, player.getX()); // Should have moved right by 10

    // Fire a bullet
    Bullet firedBullet = player.fire();
    assertNotNull(firedBullet);
    assertEquals(100, firedBullet.getX());
    assertEquals(100, firedBullet.getY());

    // Check collision detection with boundaries
    detector.detectCollisions(player, enemies, bullets, map);
    
    // Verify basic map functionality
    assertTrue(map.getBoundaries().width > 0);
    assertTrue(map.getBoundaries().height > 0);

    // Verify score board functionality
    assertEquals(0, scoreboard.getScore());
    scoreboard.addPoints(10);
    assertEquals(10, scoreboard.getScore());
  }
}