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
  private static final int DEFAULT_HEALTH = 100;

  /**
   * Constructor for Tank.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Tank(int x, int y) {
    this.x = x;
    this.y = y;
    this.health = DEFAULT_HEALTH;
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
   * @param direction the direction to move ('U', 'D', 'L', 'R')
   */
  public void move(char direction) {
    switch (direction) {
      case 'U':
        moveUp();
        break;
      case 'D':
        moveDown();
        break;
      case 'L':
        moveLeft();
        break;
      case 'R':
        moveRight();
        break;
      default:
        // Do nothing for invalid direction
    }
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return the fired bullet
   */
  public Bullet fire() {
    return new Bullet(x, y);
  }

  /**
   * Gets the current x coordinate of the tank.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the current y coordinate of the tank.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }

  /**
   * Gets the health of the tank.
   *
   * @return health value
   */
  public int getHealth() {
    return health;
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