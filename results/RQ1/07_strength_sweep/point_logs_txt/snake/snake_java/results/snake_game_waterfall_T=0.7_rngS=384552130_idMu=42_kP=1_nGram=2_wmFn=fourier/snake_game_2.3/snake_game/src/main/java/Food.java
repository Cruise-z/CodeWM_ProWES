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
 * Food entity that handles generation and consumption logic.
 */
public class Food {
  private int x;
  private int y;

  /**
   * Default constructor for Food.
   */
  public Food() {
    // Food position will be initialized when generated
  }

  /**
   * Generates food at a random position that doesn't overlap with the snake.
   *
   * @param snake the snake object to avoid overlapping with
   * @param map the map object to determine valid positions
   */
  public void generate(Snake snake, Map map) {
    // Generate a random position until we find one that doesn't collide with snake
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random coordinates within the game board
      x = (int) (Math.random() * 24) * 25; // 0 to 575 in steps of 25
      y = (int) (Math.random() * 24) * 25; // 0 to 575 in steps of 25
      
      // Check if the position is valid (not on snake body)
      validPosition = true;
      for (int i = 0; i < snake.getLength(); i++) {
        if (x == snake.getX(i) && y == snake.getY(i)) {
          validPosition = false;
          break;
        }
      }
      
      // Additional check if position is on map boundary
      if (validPosition && map != null) {
        validPosition = !map.isOutOfBounds(x, y);
      }
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake the snake object to check against
   * @param map the map object to check against
   * @return true if the snake head is at the same position as the food, false otherwise
   */
  public boolean consume(Snake snake, Map map) {
    // Check if snake head is at the same position as food
    if (snake.getX() == x && snake.getY() == y) {
      return true;
    }
    return false;
  }

  /**
   * Gets the x-coordinate of the food.
   *
   * @return x-coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y-coordinate of the food.
   *
   * @return y-coordinate of the food
   */
  public int getY() {
    return y;
  }
}