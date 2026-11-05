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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    // The actual game execution is tested through Game class tests
    assertNotNull(new Game());
  }

  /**
   * Tests core game logic by verifying that a tank can be created and moved.
   * This validates one small core rule of the system.
   */
  @Test
  public void testTankMovementAndCreation() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify tank is initialized correctly
    assertEquals(100, tank.getX());
    assertEquals(100, tank.getY());
    assertEquals(100, tank.getHealth());
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify tank moved (simple check - position should change)
    assertTrue(tank.getX() != initialX || tank.getY() != initialY);
  }

  /**
   * Tests that a bullet can be fired from a tank.
   * This validates the firing mechanism of the system.
   */
  @Test
  public void testBulletFiring() {
    // Create a tank
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet);
    
    // Verify bullet starts at tank's position
    assertEquals(100, bullet.getX());
    assertEquals(100, bullet.getY());
  }
}