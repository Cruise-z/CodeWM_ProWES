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
    this.x = 0;
    this.y = 0;
  }

  /**
   * Generates food at a random location that doesn't overlap with the snake.
   *
   * @param snake the snake object to avoid when generating food
   * @param map the game map to use for bounds checking
   */
  public void generate(Snake snake, Map map) {
    // This is a simplified implementation. In a real game, we would ensure
    // the food does not appear on top of the snake.
    // For now, we'll just set a random position within the map bounds.
    int boardWidth = 600;
    int boardHeight = 600;
    int unitSize = 25;
    
    // Generate random coordinates
    x = (int) (Math.random() * (boardWidth / unitSize)) * unitSize;
    y = (int) (Math.random() * (boardHeight / unitSize)) * unitSize;
    
    // Ensure food doesn't spawn on snake (simplified check)
    boolean onSnake = false;
    for (int i = 0; i < snake.getLength(); i++) {
      if (snake.getX(i) == x && snake.getY(i) == y) {
        onSnake = true;
        break;
      }
    }
    
    // If food is on snake, regenerate
    if (onSnake) {
      generate(snake, map);
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake the snake object to check against
   * @param map the game map to use for bounds checking
   * @return true if the snake head is at the same position as the food, false otherwise
   */
  public boolean consume(Snake snake, Map map) {
    return snake.getXHead() == x && snake.getYHead() == y;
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