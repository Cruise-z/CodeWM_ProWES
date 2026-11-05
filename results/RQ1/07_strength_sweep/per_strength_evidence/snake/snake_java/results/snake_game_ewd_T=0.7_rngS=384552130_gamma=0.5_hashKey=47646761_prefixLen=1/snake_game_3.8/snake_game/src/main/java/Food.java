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
   * Default constructor for Food class.
   */
  public Food() {
    this.x = 0;
    this.y = 0;
  }

  /**
   * Generate food at a random location that does not overlap with the snake.
   *
   * @param snake the snake object to avoid when generating food
   * @param map the map object to define boundaries
   */
  public void generate(Snake snake, Map map) {
    // This is a simplified implementation that generates food at a random location
    // In a real implementation, this would ensure the food doesn't appear on the snake
    this.x = (int) (Math.random() * map.getWidth() / 25) * 25;
    this.y = (int) (Math.random() * map.getHeight() / 25) * 25;
    
    // Ensure food doesn't appear on snake (simplified)
    boolean onSnake;
    do {
      onSnake = false;
      for (int i = 0; i < snake.getLength(); i++) {
        if (snake.getX()[i] == x && snake.getY()[i] == y) {
          onSnake = true;
          break;
        }
      }
      if (onSnake) {
        this.x = (int) (Math.random() * map.getWidth() / 25) * 25;
        this.y = (int) (Math.random() * map.getHeight() / 25) * 25;
      }
    } while (onSnake);
  }

  /**
   * Get the x coordinate of the food.
   *
   * @return x coordinate
   */
  public int getX() {
    return x;
  }

  /**
   * Get the y coordinate of the food.
   *
   * @return y coordinate
   */
  public int getY() {
    return y;
  }

  /**
   * Consume the food (in this simple implementation, just reset coordinates).
   */
  public void consume() {
    // In a more complex implementation, this might trigger food regeneration
    this.x = -1;  // Mark as consumed
    this.y = -1;
  }
}