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
 * Food represents the food entity in the game.
 * It handles generation and consumption of food.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor for Food class.
   * Initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    this.position = new Point(0, 0);
  }

  /**
   * Generates a new food position that does not collide with the snake or map boundaries.
   *
   * @param snake The snake object to avoid when generating food
   * @param map The map object to check boundaries
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random x and y coordinates within the board
      int x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
      int y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
      
      // Create a temporary point for checking
      Point tempPoint = new Point(x, y);
      
      // Check if the generated position is not occupied by the snake
      boolean onSnake = false;
      for (Point segment : snake.getBody()) {
        if (segment.equals(tempPoint)) {
          onSnake = true;
          break;
        }
      }
      
      // If not on snake, it's a valid position
      if (!onSnake) {
        position = tempPoint;
        validPosition = true;
      }
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake The snake object to check against
   * @return true if snake head is at the same position as food, false otherwise
   */
  public boolean consume(Snake snake) {
    return snake.getHead().equals(position);
  }

  /**
   * Draws the food on the screen.
   *
   * @param g The Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}