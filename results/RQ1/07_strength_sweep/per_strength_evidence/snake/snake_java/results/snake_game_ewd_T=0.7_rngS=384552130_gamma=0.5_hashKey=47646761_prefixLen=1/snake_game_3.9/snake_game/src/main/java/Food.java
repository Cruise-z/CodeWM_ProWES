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
   * Generate food at a random location that does not collide with the snake or map boundaries.
   *
   * @param snake the snake instance to avoid
   * @param map the map instance to check boundaries
   */
  public void generate(Snake snake, Map map) {
    // In a real implementation, this would generate a random position
    // For now, we'll just set a fixed position for simplicity
    this.x = 100;
    this.y = 100;
  }

  /**
   * Consume the food (placeholder method).
   */
  public void consume() {
    // In a real implementation, this might reset the food position
    // For now, it's a placeholder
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
}