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
   * @param snake the snake object to avoid when generating food
   * @param map the game map to use for collision checking
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random coordinates within the game board
      x = (int) (Math.random() * map.getWidth());
      y = (int) (Math.random() * map.getHeight());
      
      // Check if the generated position overlaps with the snake
      validPosition = !snake.getX()[0] == x && !snake.getY()[0] == y;
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake the snake object to check against
   * @param map the game map to use for collision checking
   * @return true if the snake has consumed the food, false otherwise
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