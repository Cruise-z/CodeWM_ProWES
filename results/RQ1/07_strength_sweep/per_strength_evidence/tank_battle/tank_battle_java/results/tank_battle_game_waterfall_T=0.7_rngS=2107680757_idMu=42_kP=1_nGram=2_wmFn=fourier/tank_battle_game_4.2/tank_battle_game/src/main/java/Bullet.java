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
  private static final int DEFAULT_X = 0;
  private static final int DEFAULT_Y = 0;
  private static final int MOVE_DISTANCE = 20;

  /**
   * Default constructor initializes bullet with default position.
   */
  public Bullet() {
    this(DEFAULT_X, DEFAULT_Y);
  }

  /**
   * Constructor initializes bullet with specified position.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Bullet(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Moves the bullet forward.
   * In a real implementation, this might involve checking boundaries or obstacles.
   */
  public void move() {
    // Simple movement - increment y by move distance (bullet moves upward)
    y -= MOVE_DISTANCE;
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