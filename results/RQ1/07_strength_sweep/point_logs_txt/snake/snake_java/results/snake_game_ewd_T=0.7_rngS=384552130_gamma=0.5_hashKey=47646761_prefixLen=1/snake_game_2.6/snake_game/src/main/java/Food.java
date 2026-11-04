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
import java.util.Random;

/**
 * Food represents the food entity in the game that the snake can consume.
 */
public class Food {
  private static final int FOOD_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor initializes the food with a random position.
   */
  public Food() {
    this.position = new Point(0, 0);
    this.random = new Random();
  }

  /**
   * Generate a new position for the food.
   *
   * @param snake The snake instance to avoid placing food on top of it
   * @param map The game map to ensure food is placed within boundaries
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random coordinates within the game board
      int x = random.nextInt(map.getWidth() / FOOD_SIZE) * FOOD_SIZE;
      int y = random.nextInt(map.getHeight() / FOOD_SIZE) * FOOD_SIZE;
      
      // Create a temporary point for checking
      Point tempPoint = new Point(x, y);
      
      // Ensure food doesn't appear on snake body
      boolean onSnake = false;
      for (Point segment : snake.getBody()) {
        if (segment.equals(tempPoint)) {
          onSnake = true;
          break;
        }
      }
      
      // If position is valid (not on snake), set it as food position
      if (!onSnake) {
        position = tempPoint;
        validPosition = true;
      }
    }
  }

  /**
   * Get the current position of the food.
   *
   * @return Position of the food as Point
   */
  public Point getPosition() {
    return position;
  }
}