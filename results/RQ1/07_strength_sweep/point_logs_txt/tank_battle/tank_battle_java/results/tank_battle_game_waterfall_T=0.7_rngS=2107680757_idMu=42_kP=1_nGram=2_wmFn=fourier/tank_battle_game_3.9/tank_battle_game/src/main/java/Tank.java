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
 * Tank class represents a tank entity in the game.
 */
public class Tank {
  private int x;
  private int y;
  private int health;
  private static final int DEFAULT_HEALTH = 100;
  private static final int DEFAULT_X = 0;
  private static final int DEFAULT_Y = 0;

  /**
   * Default constructor initializes tank with default position and health.
   */
  public Tank() {
    this(DEFAULT_X, DEFAULT_Y, DEFAULT_HEALTH);
  }

  /**
   * Constructor initializes tank with specified position and default health.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Tank(int x, int y) {
    this(x, y, DEFAULT_HEALTH);
  }

  /**
   * Constructor initializes tank with specified position and health.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   * @param health initial health value
   */
  public Tank(int x, int y, int health) {
    this.x = x;
    this.y = y;
    this.health = health;
  }

  /**
   * Moves the tank to a new position.
   * In a real implementation, this might involve checking boundaries or obstacles.
   */
  public void move() {
    // Simple movement - increment x and y coordinates
    x += 10;
    y += 10;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return Bullet object if successful, null otherwise
   */
  public Bullet fire() {
    // For simplicity, we're just returning a new bullet at the tank's current position
    return new Bullet(x, y);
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
   * Gets the current health of the tank.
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