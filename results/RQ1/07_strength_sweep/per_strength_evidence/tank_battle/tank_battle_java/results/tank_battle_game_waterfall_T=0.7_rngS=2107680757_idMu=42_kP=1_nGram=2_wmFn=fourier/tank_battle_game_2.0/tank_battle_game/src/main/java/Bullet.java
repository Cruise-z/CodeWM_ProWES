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
 * Bullet class represents a bullet entity in the game.
 */
public class Bullet {
  private int x;
  private int y;
  private int width;
  private int height;

  /**
   * Constructor for Bullet.
   *
   * @param x      The x coordinate of the bullet
   * @param y      The y coordinate of the bullet
   * @param width  The width of the bullet
   * @param height The height of the bullet
   */
  public Bullet(int x, int y, int width, int height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }

  /**
   * Moves the bullet.
   */
  public void move() {
    // Simplified movement logic - bullet moves right
    this.x += 10;
  }

  /**
   * Gets the x coordinate of the bullet.
   *
   * @return The x coordinate
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the y coordinate of the bullet.
   *
   * @return The y coordinate
   */
  public int getY() {
    return this.y;
  }

  /**
   * Gets the width of the bullet.
   *
   * @return The width
   */
  public int getWidth() {
    return this.width;
  }

  /**
   * Gets the height of the bullet.
   *
   * @return The height
   */
  public int getHeight() {
    return this.height;
  }
}