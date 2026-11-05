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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This validates the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * Verifies that when a bullet hits a tank, the tank's health decreases.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Game game = new Game();
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Place bullet at same position as player to trigger collision
    bullet = new Bullet(player.getX(), player.getY());
    
    // Store initial health
    int initialHealth = player.getHealth();
    
    // Manually simulate collision by directly calling collision detector
    CollisionDetector detector = game.getCollisionDetector();
    detector.detectCollisions(game);
    
    // Verify that player health decreased
    assertTrue(player.getHealth() < initialHealth);
  }
}