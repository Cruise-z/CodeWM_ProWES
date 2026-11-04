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
 * It handles the generation and consumption of food.
 */
public class Food {
  private Point position;
  private final Random random;
  private static final int UNIT_SIZE = 25;

  /**
   * Constructor initializes the food with a random generator.
   *
   * @param random the random number generator to use
   */
  public Food(Random random) {
    this.random = random;
    this.position = new Point();
  }

  /**
   * Generates a new position for the food that does not overlap with the snake's body.
   *
   * @param snakeBody the snake's body segments
   * @param map the game map for boundary checking
   */
  public void generate(List<Point> snakeBody, Map map) {
    boolean validPosition;
    do {
      validPosition = true;
      // Generate a random position within the map boundaries
      int x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
      int y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
      position.setLocation(x, y);

      // Check if the generated position overlaps with any snake segment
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
   * @return the position as a Point
   */
  public Point getPosition() {
    return position;
  }

  /**
   * Consumes the food (currently does nothing, but can be extended for future features).
   */
  public void consume() {
    // Currently, consuming food just removes it from the game
    // This method could be extended to handle special food types or effects
  }
}