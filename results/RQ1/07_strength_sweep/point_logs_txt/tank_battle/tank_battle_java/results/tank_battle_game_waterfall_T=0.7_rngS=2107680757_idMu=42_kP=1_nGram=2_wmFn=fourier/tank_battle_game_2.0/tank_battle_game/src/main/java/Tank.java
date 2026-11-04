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
  private int width;
  private int height;
  private int health;

  /**
   * Constructor for Tank.
   *
   * @param x      The x coordinate of the tank
   * @param y      The y coordinate of the tank
   * @param width  The width of the tank
   * @param height The height of the tank
   */
  public Tank(int x, int y, int width, int height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.health = 100;
  }

  /**
   * Moves the tank.
   */
  public void move() {
    // Simplified movement logic - tank moves right
    this.x += 5;
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return A new bullet if the tank can fire, null otherwise
   */
  public Bullet fire() {
    // Simplified firing logic - tank fires a bullet to the right
    return new Bullet(this.x + this.width, this.y + this.height / 2, 10, 5);
  }

  /**
   * Gets the x coordinate of the tank.
   *
   * @return The x coordinate
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the y coordinate of the tank.
   *
   * @return The y coordinate
   */
  public int getY() {
    return this.y;
  }

  /**
   * Gets the width of the tank.
   *
   * @return The width
   */
  public int getWidth() {
    return this.width;
  }

  /**
   * Gets the height of the tank.
   *
   * @return The height
   */
  public int getHeight() {
    return this.height;
  }

  /**
   * Gets the health of the tank.
   *
   * @return The health
   */
  public int getHealth() {
    return this.health;
  }

  /**
   * Sets the health of the tank.
   *
   * @param health The new health value
   */
  public void setHealth(int health) {
    this.health = health;
  }
}