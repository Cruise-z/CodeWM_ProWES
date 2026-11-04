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
   *
   * @param random Random number generator for food placement
   */
  public Food(Random random) {
    this.x = 0;
    this.y = 0;
    generate(null, null); // Generate initial food position
  }

  /**
   * Generates a new food item at a random position that doesn't overlap with the snake.
   *
   * @param snakeBody The current snake body segments to avoid
   * @param map The game map for boundary checking
   */
  public void generate(List<Point> snakeBody, Map map) {
    // Generate a random position until we find one that doesn't collide with snake body
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random coordinates within the game board
      x = (int) (Math.random() * 24) * FOOD_SIZE;
      y = (int) (Math.random() * 24) * FOOD_SIZE;
      
      // Check if the generated position collides with any snake segment
      validPosition = true;
      if (snakeBody != null) {
        for (Point segment : snakeBody) {
          if (segment.x == x && segment.y == y) {
            validPosition = false;
            break;
          }
        }
      }
      
      // Additional check for map boundaries if map is provided
      if (map != null && validPosition) {
        validPosition = !map.checkCollision(x, y);
      }
    }
  }

  /**
   * Gets the x-coordinate of the food item.
   *
   * @return The x-coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y-coordinate of the food item.
   *
   * @return The y-coordinate of the food
   */
  public int getY() {
    return y;
  }
}