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
  private static final int SPEED = 5;
  private static final int SIZE = 30;

  /**
   * Constructor for Tank.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   * @param health initial health value
   */
  public Tank(int x, int y, int health) {
    this.x = x;
    this.y = y;
    this.health = health;
  }

  /**
   * Moves the tank up.
   */
  public void moveUp() {
    this.y -= SPEED;
  }

  /**
   * Moves the tank down.
   */
  public void moveDown() {
    this.y += SPEED;
  }

  /**
   * Moves the tank left.
   */
  public void moveLeft() {
    this.x -= SPEED;
  }

  /**
   * Moves the tank right.
   */
  public void moveRight() {
    this.x += SPEED;
  }

  /**
   * Moves the tank in the specified direction.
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
   * Fires a bullet from the tank.
   *
   * @return the fired bullet
   */
  public Bullet fire() {
    // For simplicity, bullets are fired from the center of the tank
    return new Bullet(this.x + SIZE / 2, this.y + SIZE / 2);
  }

  /**
   * Gets the x coordinate of the tank.
   *
   * @return x coordinate
   */
  public int getX() {
    return this.x;
  }

  /**
   * Gets the y coordinate of the tank.
   *
   * @return y coordinate
   */
  public int getY() {
    return this.y;
  }

  /**
   * Gets the health of the tank.
   *
   * @return health value
   */
  public int getHealth() {
    return this.health;
  }

  /**
   * Sets the health of the tank.
   *
   * @param health the new health value
   */
  public void setHealth(int health) {
    this.health = health;
  }
}