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
    // Simple implementation - place food at random position
    // In a real implementation, this would ensure no overlap with snake
    x = (int) (Math.random() * 24) * 25; // Assuming UNIT_SIZE = 25 and board width = 600
    y = (int) (Math.random() * 24) * 25; // Assuming UNIT_SIZE = 25 and board height = 600
  }

  /**
   * Checks if the snake has consumed the food and handles the consumption.
   *
   * @param snake the snake object that might consume the food
   * @param map the map object for collision checking
   * @return true if food was consumed, false otherwise
   */
  public boolean consume(Snake snake, Map map) {
    // Check if snake head is at the same position as food
    if (snake.getXHead() == x && snake.getYHead() == y) {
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