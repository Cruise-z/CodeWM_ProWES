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
    generate(null); // Generate initial position
  }

  /**
   * Generates a new position for the food.
   * Ensures the new position does not collide with the snake.
   *
   * @param snake The snake object to avoid when generating food position
   */
  public void generate(Snake snake) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random position within the board
      int x = random.nextInt(24) * UNIT_SIZE; // 0 to 575
      int y = random.nextInt(24) * UNIT_SIZE; // 0 to 575
      
      // Create temporary point for checking
      Point newPosition = new Point(x, y);
      
      // If no snake provided, just set the position
      if (snake == null) {
        position = newPosition;
        validPosition = true;
      } else {
        // Check if position collides with snake body
        boolean collidesWithSnake = false;
        for (Point segment : snake.getBody()) {
          if (segment.equals(newPosition)) {
            collidesWithSnake = true;
            break;
          }
        }
        
        // If no collision, accept the position
        if (!collidesWithSnake) {
          position = newPosition;
          validPosition = true;
        }
      }
    }
  }

  /**
   * Checks if the snake has eaten the food.
   *
   * @param snake The snake object to check against
   * @return true if snake head is at the same position as food, false otherwise
   */
  public boolean isEaten(Snake snake) {
    return snake.getHead().equals(position);
  }

  /**
   * Consumes the food (called after snake eats it).
   * This method is currently a placeholder as the actual consumption
   * is handled in the Game class.
   */
  public void consume() {
    // In this implementation, consumption is handled in Game class
    // This method exists to satisfy the interface contract
  }

  /**
   * Draws the food on the screen.
   *
   * @param g The graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
    
    // Draw border around food
    g.setColor(Color.DARK_GRAY);
    g.drawOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}