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
 * Bullet represents a game entity that moves in a straight line.
 */
public class Bullet {
  // Position of the bullet
  private int x;
  private int y;
  
  // Velocity of the bullet (pixels per move)
  private int velocityX;
  private int velocityY;
  
  // Size of the bullet (for collision detection)
  private static final int SIZE = 5;

  /**
   * Constructor initializes a bullet at the specified position with velocity.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   * @param velocityX horizontal velocity
   * @param velocityY vertical velocity
   */
  public Bullet(int x, int y, int velocityX, int velocityY) {
    this.x = x;
    this.y = y;
    this.velocityX = velocityX;
    this.velocityY = velocityY;
  }

  /**
   * Moves the bullet according to its velocity.
   */
  public void move() {
    this.x += this.velocityX;
    this.y += this.velocityY;
  }

  /**
   * Gets the x coordinate of the bullet.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y coordinate of the bullet.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }

  /**
   * Gets the size of the bullet.
   *
   * @return size of the bullet
   */
  public int getSize() {
    return SIZE;
  }
}