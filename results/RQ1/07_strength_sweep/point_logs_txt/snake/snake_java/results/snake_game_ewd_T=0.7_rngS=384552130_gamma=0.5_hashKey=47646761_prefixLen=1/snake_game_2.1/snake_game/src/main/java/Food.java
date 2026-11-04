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
 * Food represents the food item in the snake game.
 */
public class Food {
  private static final int INITIAL_X = 0;
  private static final int INITIAL_Y = 0;
  private static final int UNIT_SIZE = 25;

  private int x;
  private int y;
  private boolean visible;

  /**
   * Constructor for the Food class.
   * Initializes the food at a default position and makes it invisible.
   */
  public Food() {
    this.x = INITIAL_X;
    this.y = INITIAL_Y;
    this.visible = false;
  }

  /**
   * Generates a new food item at a random position on the game board.
   */
  public void generate() {
    // In a real implementation, this would generate a random position
    // For now, we'll just make it visible at a fixed location
    this.x = 100;
    this.y = 100;
    this.visible = true;
  }

  /**
   * Checks if the food has been consumed by the snake.
   *
   * @param snakeHeadX x-coordinate of the snake's head
   * @param snakeHeadY y-coordinate of the snake's head
   * @return true if the food is consumed, false otherwise
   */
  public boolean isConsumed(int snakeHeadX, int snakeHeadY) {
    if (!visible) {
      return false;
    }
    
    // Simple collision detection: check if snake head is at the same position as food
    return (x == snakeHeadX && y == snakeHeadY);
  }

  /**
   * Consumes the food item, making it invisible.
   */
  public void consume() {
    this.visible = false;
  }

  /**
   * Gets the x-coordinate of the food.
   *
   * @return x-coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y-coordinate of the food.
   *
   * @return y-coordinate of the food
   */
  public int getY() {
    return y;
  }

  /**
   * Checks if the food is currently visible on the game board.
   *
   * @return true if the food is visible, false otherwise
   */
  public boolean isVisible() {
    return visible;
  }
}