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
 * Food represents the food item in the snake game.
 * It handles food generation and consumption.
 */
public class Food {
  private Point position;
  private final Random random;

  /**
   * Constructor initializes the food with a random generator.
   *
   * @param random Random number generator for positioning
   */
  public Food(Random random) {
    this.random = random;
    this.position = new Point();
  }

  /**
   * Generates a new position for the food that does not overlap with the snake's body.
   *
   * @param snakeBody List of points representing the snake's body
   * @param map       Game map for boundary checking
   */
  public void generate(List<Point> snakeBody, Map map) {
    boolean validPosition;
    do {
      validPosition = true;
      // Generate random position within map boundaries
      position.x = random.nextInt(map.getWidth() / 25) * 25;
      position.y = random.nextInt(map.getHeight() / 25) * 25;
      
      // Check if position overlaps with snake body
      for (Point segment : snakeBody) {
        if (segment.equals(position)) {
          validPosition = false;
          break;
        }
      }
    } while (!validPosition);
  }

  /**
   * Gets the current position of the food.
   *
   * @return Point representing the food's position
   */
  public Point getPosition() {
    return position;
  }

  /**
   * Consumes the food (currently a placeholder method).
   * In a more complex implementation, this could trigger effects or animations.
   */
  public void consume() {
    // Placeholder for food consumption logic
  }
}