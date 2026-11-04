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
   * Moves the bullet upwards.
   */
  public void moveUp() {
    this.y -= SPEED;
  }

  /**
   * Moves the bullet downwards.
   */
  public void moveDown() {
    this.y += SPEED;
  }

  /**
   * Moves the bullet to the left.
   */
  public void moveLeft() {
    this.x -= SPEED;
  }

  /**
   * Moves the bullet to the right.
   */
  public void moveRight() {
    this.x += SPEED;
  }

  /**
   * Moves the bullet in the specified direction.
   *
   * @param direction the direction to move ('up', 'down', 'left', 'right')
   */
  public void move(String direction) {
    switch (direction.toLowerCase()) {
      case "up":
        moveUp();
        break;
      case "down":
        moveDown();
        break;
      case "left":
        moveLeft();
        break;
      case "right":
        moveRight();
        break;
      default:
        // Do nothing for invalid directions
    }
  }

  /**
   * Moves the bullet one step in its current trajectory.
   * For simplicity, assumes the bullet moves in a fixed direction (up).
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

  /**
   * Gets the size of the bullet.
   *
   * @return size value
   */
  public int getSize() {
    return SIZE;
  }
}