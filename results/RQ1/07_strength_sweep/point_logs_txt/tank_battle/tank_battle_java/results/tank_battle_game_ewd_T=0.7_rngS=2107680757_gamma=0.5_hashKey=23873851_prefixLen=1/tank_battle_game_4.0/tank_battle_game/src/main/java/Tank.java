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

/**
 * Tank represents a game entity that can move and fire bullets.
 */
public class Tank {
  // Position of the tank
  private int x;
  private int y;
  
  // Health of the tank
  private int health;
  
  // Speed of the tank movement
  private static final int SPEED = 5;
  
  // Size of the tank (for collision detection)
  private static final int SIZE = 30;

  /**
   * Constructor initializes a tank at the specified position.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Tank(int x, int y) {
    this.x = x;
    this.y = y;
    this.health = 100;
  }

  /**
   * Moves the tank one step in its current direction.
   */
  public void move() {
    // For simplicity, we're moving the tank down
    this.y += SPEED;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return a new Bullet object or null if no bullet can be fired
   */
  public Bullet fire() {
    // For simplicity, we're firing a bullet upward
    return new Bullet(x + SIZE / 2, y, 0, -10);
  }

  /**
   * Gets the x coordinate of the tank.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y coordinate of the tank.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }

  /**
   * Gets the health of the tank.
   *
   * @return health value
   */
  public int getHealth() {
    return health;
  }

  /**
   * Sets the health of the tank.
   *
   * @param health new health value
   */
  public void setHealth(int health) {
    this.health = health;
  }
}