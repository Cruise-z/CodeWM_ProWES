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
    // In a full implementation, this would handle actual movement logic
    // For now, we'll just simulate movement by changing position
    this.x += SPEED;
    this.y += SPEED;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return a new Bullet object or null if no bullet can be fired
   */
  public Bullet fire() {
    // In a full implementation, this would create a bullet at the tank's position
    // For now, we'll return a simple bullet with a fixed position
    return new Bullet(x + SIZE / 2, y + SIZE / 2);
  }

  /**
   * Gets the current x coordinate of the tank.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the current y coordinate of the tank.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }

  /**
   * Gets the health of the tank.
   *
   * @return health points
   */
  public int getHealth() {
    return health;
  }
}