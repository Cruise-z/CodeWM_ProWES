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
   * Generate food at a random location that doesn't overlap with the snake.
   *
   * @param snake The snake object to avoid overlapping with
   * @param map The game map to determine valid locations
   */
  public void generate(Snake snake, Map map) {
    // In a real implementation, this would place food at a random location
    // that's not occupied by the snake or walls. For simplicity, we'll
    // just place it at a fixed location here.
    this.x = 200;
    this.y = 200;
  }

  /**
   * Consume the food (in a real implementation, this might trigger respawning).
   */
  public void consume() {
    // In a real implementation, this might reset the food position or
    // perform other cleanup operations.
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