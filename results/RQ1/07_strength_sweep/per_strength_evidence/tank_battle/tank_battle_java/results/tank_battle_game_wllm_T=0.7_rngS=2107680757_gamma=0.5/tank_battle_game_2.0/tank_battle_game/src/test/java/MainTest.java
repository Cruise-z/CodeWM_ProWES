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
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that game entities are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
  }

  /**
   * Tests core collision detection rule: player-tank collision.
   * This validates one small core rule.
   */
  @Test
  public void testPlayerTankCollisionDetection() {
    // Create a simple game scenario
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    assertNotNull(player, "Player tank should exist");
    
    // Get the first enemy tank
    Tank[] enemies = game.getEnemies();
    assertNotNull(enemies, "Enemies array should exist");
    assertTrue(enemies.length > 0, "There should be at least one enemy");
    
    Tank enemy = enemies[0];
    assertNotNull(enemy, "First enemy should exist");
    
    // Verify initial health
    assertEquals(100, player.getHealth(), "Player should start with 100 health");
    assertEquals(100, enemy.getHealth(), "Enemy should start with 100 health");
    
    // Simulate a collision by moving player to enemy position
    player.setX(enemy.getX());
    player.setY(enemy.getY());
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(player, enemies, game.getBullets(), game.getMap());
    
    // After collision, both tanks should have taken damage
    assertTrue(player.getHealth() < 100, "Player should have taken damage after collision");
    assertTrue(enemy.getHealth() < 100, "Enemy should have taken damage after collision");
  }
}