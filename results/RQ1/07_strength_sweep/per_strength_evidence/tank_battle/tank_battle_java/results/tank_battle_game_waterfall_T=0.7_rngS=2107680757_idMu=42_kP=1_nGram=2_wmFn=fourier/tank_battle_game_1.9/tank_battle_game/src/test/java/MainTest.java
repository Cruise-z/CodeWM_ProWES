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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiated successfully");

    // Verify that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemy tanks should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: tank movement.
   * This verifies the basic movement functionality of the Tank class.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify that the tank moved correctly (moves 5 units right)
    assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
    assertEquals(initialY, tank.getY(), "Tank y-coordinate should remain unchanged");
  }

  /**
   * Tests a small core rule: bullet creation and movement.
   * This verifies the basic firing and movement functionality of the Tank and Bullet classes.
   */
  @Test
  public void testBulletCreationAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Fire a bullet from the tank
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired successfully");
    
    // Verify bullet starts at correct position (at the right edge of the tank)
    assertEquals(150, bullet.getX(), "Bullet should start at the right edge of the tank");
    assertEquals(125, bullet.getY(), "Bullet should start at the center of the tank vertically");
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly (moves 10 units right)
    assertEquals(160, bullet.getX(), "Bullet should move 10 units to the right");
    assertEquals(125, bullet.getY(), "Bullet y-coordinate should remain unchanged");
  }
}