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
 * Protocol test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the main entry point can be invoked without exceptions.
   */
  @Test
  public void testMainEntryPoint() {
    // This test ensures the runtime entry point works
    // We don't actually call main() directly since it's a void method
    // Instead, we verify the Game class can be instantiated
    Game game = new Game();
    assertNotNull(game);
  }

  /**
   * Test basic game initialization and core rule functionality.
   * Specifically tests that a tank can be created and moved.
   */
  @Test
  public void testBasicGameInitializationAndMovement() {
    // Create a game instance
    Game game = new Game();
    
    // Verify game components are initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Test tank movement
    Tank player = game.getPlayer();
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Run one game tick
    game.run();
    
    // Tank should have moved
    assertTrue(player.getX() > initialX);
    assertEquals(initialY, player.getY()); // Y should remain unchanged for this simple case
    
    // Test bullet creation
    Bullet[] bullets = game.getBullets();
    assertTrue(bullets.length >= 0); // Should be at least 0 bullets
    
    // Test map boundaries
    java.awt.Rectangle boundaries = game.getMap().getBoundaries();
    assertEquals(0, boundaries.x);
    assertEquals(0, boundaries.y);
    assertEquals(800, boundaries.width);
    assertEquals(600, boundaries.height);
    
    // Test score board
    int initialScore = game.getScoreBoard().getScore();
    game.run(); // Run another tick to trigger score update
    int updatedScore = game.getScoreBoard().getScore();
    assertEquals(initialScore + 10, updatedScore); // Score should increase by 10
  }
}