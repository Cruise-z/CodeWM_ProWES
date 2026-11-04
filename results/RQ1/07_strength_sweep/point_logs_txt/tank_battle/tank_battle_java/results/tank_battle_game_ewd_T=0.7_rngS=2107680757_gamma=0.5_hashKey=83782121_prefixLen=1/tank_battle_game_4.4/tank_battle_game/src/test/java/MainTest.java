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

package com.example.tankgame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Tests core game logic by creating a simple scenario and verifying basic operations.
   * This covers one small core rule - tank movement and collision detection.
   */
  @Test
  public void testBasicGameLogic() {
    // Create game components directly to test core logic
    Map map = new Map();
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(150, 100); // Close enough to potentially collide
    
    // Verify tank initialization
    assertEquals(100, player.getX());
    assertEquals(100, player.getY());
    assertEquals(100, player.getHealth());
    
    // Test tank movement
    player.move();
    assertEquals(105, player.getX()); // Should have moved 5 units
    
    // Test bullet creation
    Bullet bullet = player.fire();
    assertNotNull(bullet);
    assertEquals(140, bullet.getX()); // Should start at tank's position + width
    assertEquals(120, bullet.getY()); // Should start at tank's center
    
    // Test map boundaries
    assertTrue(map.isWithinBounds(100, 100));
    assertFalse(map.isWithinBounds(-10, 100));
    
    // Test collision detection setup (without full implementation)
    CollisionDetector detector = new CollisionDetector();
    assertNotNull(detector);
    
    // Test score board
    ScoreBoard scoreboard = new ScoreBoard();
    assertEquals(0, scoreboard.getScore());
    
    // Test score update
    scoreboard.updateScore();
    assertEquals(1, scoreboard.getScore());
  }
}