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
  private static final int MOVE_DISTANCE = 10;

  /**
   * Constructor for Tank with default health.
   *
   * @param x initial x position
   * @param y initial y position
   */
  public Tank(int x, int y) {
    this(x, y, DEFAULT_HEALTH);
  }

  /**
   * Constructor for Tank with specified health.
   *
   * @param x initial x position
   * @param y initial y position
   * @param health initial health value
   */
  public Tank(int x, int y, int health) {
    this.x = x;
    this.y = y;
    this.health = health;
  }

  /**
   * Moves the tank one step in its current direction.
   * In a simplified implementation, we just move right.
   */
  public void move() {
    this.x += MOVE_DISTANCE;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return a new Bullet object
   */
  public Bullet fire() {
    return new Bullet(this.x, this.y);
  }

  /**
   * Gets the current x position of the tank.
   *
   * @return x position
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the current y position of the tank.
   *
   * @return y position
   */
  public int getY() {
    return this.y;
  }

  /**
   * Gets the current health of the tank.
   *
   * @return health value
   */
  public int getHealth() {
    return this.health;
  }
}