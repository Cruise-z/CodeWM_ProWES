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
  
  // Speed of the bullet movement
  private static final int SPEED = 10;
  
  // Size of the bullet (for collision detection)
  private static final int SIZE = 5;

  /**
   * Constructor initializes a bullet at the specified position.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Bullet(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Moves the bullet one step in its current direction.
   */
  public void move() {
    // In a full implementation, this would handle actual movement logic
    // For now, we'll just simulate movement by changing position
    this.x += SPEED;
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

  /**
   * Gets the size of the bullet.
   *
   * @return size value
   */
  public int getSize() {
    return SIZE;
  }
}