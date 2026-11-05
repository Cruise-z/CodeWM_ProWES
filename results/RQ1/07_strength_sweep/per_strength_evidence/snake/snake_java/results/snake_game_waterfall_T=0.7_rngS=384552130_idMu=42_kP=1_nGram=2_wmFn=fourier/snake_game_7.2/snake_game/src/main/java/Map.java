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
 * Map entity that manages game map boundaries and collision detection.
 */
public class Map {
  private final int boardWidth;
  private final int boardHeight;
  private final int unitSize;

  /**
   * Initializes the map with board dimensions and unit size.
   *
   * @param boardWidth the width of the game board
   * @param boardHeight the height of the game board
   * @param unitSize the size of each unit on the board
   */
  public Map(int boardWidth, int boardHeight, int unitSize) {
    this.boardWidth = boardWidth;
    this.boardHeight = boardHeight;
    this.unitSize = unitSize;
  }

  /**
   * Checks if the snake has collided with the boundaries or itself.
   *
   * @param snake the snake object to check for collisions
   * @return true if collision detected, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    // Get snake head position
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    
    // Check boundary collision
    if (headX < 0 || headX >= boardWidth / unitSize || headY < 0 || headY >= boardHeight / unitSize) {
      return true;
    }
    
    // Check self collision (skip the head)
    int length = snake.getLength();
    int[] x = snake.getX();
    int[] y = snake.getY();
    
    for (int i = 1; i < length; i++) {
      if (x[0] == x[i] && y[0] == y[i]) {
        return true;
      }
    }
    
    return false;
  }
}