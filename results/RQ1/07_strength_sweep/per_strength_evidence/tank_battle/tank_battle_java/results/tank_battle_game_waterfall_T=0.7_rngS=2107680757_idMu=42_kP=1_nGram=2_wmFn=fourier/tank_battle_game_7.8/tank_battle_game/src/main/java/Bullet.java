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
  private static final int SPEED = 10;
  private static final int SIZE = 5;

  /**
   * Constructor for Bullet.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Bullet(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Moves the bullet based on its current position.
   */
  public void move() {
    // Simple movement logic - moving right
    x += SPEED;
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
   * @return size value
   */
  public int getSize() {
    return SIZE;
  }
}