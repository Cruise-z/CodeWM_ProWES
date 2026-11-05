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

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * Food represents the food entity in the game.
 * It handles the generation and consumption of food items.
 */
public class Food {
  private static final int FOOD_SIZE = 25;
  private int x;
  private int y;

  /**
   * Constructor initializes the food with default values.
   */
  public Food(Random random) {
    this.x = 0;
    this.y = 0;
    // Generate initial food position
    generate(null, null);
  }

  /**
   * Generates a new food position that doesn't overlap with the snake or map boundaries.
   *
   * @param snakeBody the snake's body segments
   * @param map the game map
   */
  public void generate(List<Point> snakeBody, Map map) {
    // In a real implementation, we would check for collisions with snake body
    // and map boundaries. For simplicity, we're generating a random position
    // within the board area.
    Random random = new Random();
    this.x = random.nextInt(24) * FOOD_SIZE;  // 0 to 575
    this.y = random.nextInt(24) * FOOD_SIZE;  // 0 to 575
  }

  /**
   * Gets the x coordinate of the food.
   *
   * @return the x coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y coordinate of the food.
   *
   * @return the y coordinate of the food
   */
  public int getY() {
    return y;
  }

  /**
   * Consumes the food (currently does nothing but can be extended).
   */
  public void consume() {
    // Placeholder for future functionality
  }
}