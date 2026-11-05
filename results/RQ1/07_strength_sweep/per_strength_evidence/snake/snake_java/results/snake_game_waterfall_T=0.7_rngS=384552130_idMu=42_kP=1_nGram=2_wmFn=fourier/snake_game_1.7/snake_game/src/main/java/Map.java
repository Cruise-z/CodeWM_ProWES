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
 * Game map that handles boundary checking and collision detection.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;
  
  /**
   * Checks if the snake has collided with the boundaries or itself.
   *
   * @param snake the snake object to check for collisions
   * @return true if collision detected, false otherwise
   */
  public boolean checkCollision(Snake snake) {
    // Check boundary collision
    if (snake.getHeadX() < 0 || snake.getHeadX() >= BOARD_WIDTH / UNIT_SIZE || 
        snake.getHeadY() < 0 || snake.getHeadY() >= BOARD_HEIGHT / UNIT_SIZE) {
      return true;
    }
    
    // Check self collision (skip the head)
    for (int i = 1; i < snake.getLength(); i++) {
      if (snake.getHeadX() == snake.getX()[i] && snake.getHeadY() == snake.getY()[i]) {
        return true;
      }
    }
    
    return false;
  }
  
  /**
   * Gets the width of the game board in units.
   *
   * @return width of the game board
   */
  public int getWidth() {
    return BOARD_WIDTH / UNIT_SIZE;
  }
  
  /**
   * Gets the height of the game board in units.
   *
   * @return height of the game board
   */
  public int getHeight() {
    return BOARD_HEIGHT / UNIT_SIZE;
  }
}