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
   * Constructor for Tank with specified position.
   *
   * @param x the x coordinate of the tank's position
   * @param y the y coordinate of the tank's position
   */
  public Tank(int x, int y) {
    this(x, y, DEFAULT_HEALTH);
  }

  /**
   * Constructor for Tank with specified position and health.
   *
   * @param x the x coordinate of the tank's position
   * @param y the y coordinate of the tank's position
   * @param health the health of the tank
   */
  public Tank(int x, int y, int health) {
    this.x = x;
    this.y = y;
    this.health = health;
  }

  /**
   * Moves the tank in a fixed direction (up).
   */
  public void move() {
    this.y -= MOVE_DISTANCE;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return the bullet fired by the tank
   */
  public Bullet fire() {
    return new Bullet(this.x, this.y);
  }

  /**
   * Gets the x coordinate of the tank's position.
   *
   * @return the x coordinate
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the y coordinate of the tank's position.
   *
   * @return the y coordinate
   */
  public int getY() {
    return this.y;
  }

  /**
   * Gets the health of the tank.
   *
   * @return the health value
   */
  public int getHealth() {
    return this.health;
  }
}