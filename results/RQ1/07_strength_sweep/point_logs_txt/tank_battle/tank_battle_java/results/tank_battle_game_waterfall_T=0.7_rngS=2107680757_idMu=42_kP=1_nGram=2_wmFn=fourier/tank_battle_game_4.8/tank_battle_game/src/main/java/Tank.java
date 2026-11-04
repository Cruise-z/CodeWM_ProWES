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
  private static final int DEFAULT_HEALTH = 100;
  private static final int MOVE_DISTANCE = 10;

  /**
   * Constructor for Tank with specified position.
   *
   * @param x the initial x coordinate
   * @param y the initial y coordinate
   */
  public Tank(int x, int y) {
    this.x = x;
    this.y = y;
    this.health = DEFAULT_HEALTH;
  }

  /**
   * Default constructor for Tank.
   */
  public Tank() {
    this(0, 0);
  }

  /**
   * Moves the tank up.
   */
  public void moveUp() {
    this.y -= MOVE_DISTANCE;
  }

  /**
   * Moves the tank down.
   */
  public void moveDown() {
    this.y += MOVE_DISTANCE;
  }

  /**
   * Moves the tank left.
   */
  public void moveLeft() {
    this.x -= MOVE_DISTANCE;
  }

  /**
   * Moves the tank right.
   */
  public void moveRight() {
    this.x += MOVE_DISTANCE;
  }

  /**
   * Moves the tank in the current direction.
   * For now, it moves up. This can be extended later.
   */
  public void move() {
    moveUp();
  }

  /**
   * Fires a bullet from the tank.
   *
   * @return the fired bullet
   */
  public Bullet fire() {
    return new Bullet(this.x, this.y);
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