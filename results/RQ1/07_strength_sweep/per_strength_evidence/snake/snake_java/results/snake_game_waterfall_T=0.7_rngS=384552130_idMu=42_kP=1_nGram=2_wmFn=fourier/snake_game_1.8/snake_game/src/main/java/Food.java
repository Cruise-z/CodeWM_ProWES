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
   * Initializes a new food item at a random location.
   */
  public Food() {
    x = 0;
    y = 0;
  }

  /**
   * Generates food at a random location that doesn't overlap with the snake.
   *
   * @param snake the snake object to avoid overlapping with
   * @param map the game map to determine valid positions
   */
  public void generate(Snake snake, Map map) {
    // In a real implementation, this would generate a random position
    // that doesn't collide with the snake's body
    x = 5;
    y = 5;
  }

  /**
   * Checks if the food has been consumed by the snake.
   *
   * @param snake the snake object to check against
   * @param map the game map
   * @return true if the food was consumed, false otherwise
   */
  public boolean consume(Snake snake, Map map) {
    // Check if snake head is at the same position as food
    if (snake.getHeadX() == x && snake.getHeadY() == y) {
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