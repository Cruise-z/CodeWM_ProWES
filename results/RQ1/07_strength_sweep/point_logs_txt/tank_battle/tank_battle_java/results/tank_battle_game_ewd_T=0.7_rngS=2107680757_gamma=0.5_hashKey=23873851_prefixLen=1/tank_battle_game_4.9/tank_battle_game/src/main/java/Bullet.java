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
 * Bullet represents a game entity that moves across the screen.
 */
public class Bullet {
  // Position of the bullet
  private int x;
  private int y;
  
  // Speed of the bullet
  private static final int SPEED = 10;
  
  // Flag to indicate if the bullet has expired (gone off-screen or hit something)
  private boolean expired;

  /**
   * Constructor initializes a bullet with given position.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Bullet(int x, int y) {
    this.x = x;
    this.y = y;
    this.expired = false;
  }

  /**
   * Moves the bullet based on its current direction.
   */
  public void move() {
    // For simplicity, we're moving the bullet to the right
    this.x += SPEED;
  }

  /**
   * Checks if the bullet has expired (gone off-screen or hit something).
   *
   * @return true if the bullet is expired, false otherwise
   */
  public boolean isExpired() {
    return expired;
  }

  /**
   * Sets the expired flag for the bullet.
   *
   * @param expired the new expired status
   */
  public void setExpired(boolean expired) {
    this.expired = expired;
  }

  /**
   * Gets the current x coordinate of the bullet.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the current y coordinate of the bullet.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }
}