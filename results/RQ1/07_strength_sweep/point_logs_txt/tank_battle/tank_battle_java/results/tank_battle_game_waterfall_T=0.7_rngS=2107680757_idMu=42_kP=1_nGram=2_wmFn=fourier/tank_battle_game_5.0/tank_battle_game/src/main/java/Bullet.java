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
  private static final int MOVE_DISTANCE = 5;

  /**
   * Constructor for Bullet with specified position.
   *
   * @param x the initial x coordinate
   * @param y the initial y coordinate
   */
  public Bullet(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Moves the bullet upwards.
   */
  public void moveUp() {
    this.y -= MOVE_DISTANCE;
  }

  /**
   * Moves the bullet downwards.
   */
  public void moveDown() {
    this.y += MOVE_DISTANCE;
  }

  /**
   * Moves the bullet to the left.
   */
  public void moveLeft() {
    this.x -= MOVE_DISTANCE;
  }

  /**
   * Moves the bullet to the right.
   */
  public void moveRight() {
    this.x += MOVE_DISTANCE;
  }

  /**
   * Moves the bullet in the current direction.
   * For now, it moves up. This can be extended later.
   */
  public void move() {
    moveUp();
  }

  /**
   * Gets the x coordinate of the bullet.
   *
   * @return x coordinate
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the y coordinate of the bullet.
   *
   * @return y coordinate
   */
  public int getY() {
    return this.y;
  }
}