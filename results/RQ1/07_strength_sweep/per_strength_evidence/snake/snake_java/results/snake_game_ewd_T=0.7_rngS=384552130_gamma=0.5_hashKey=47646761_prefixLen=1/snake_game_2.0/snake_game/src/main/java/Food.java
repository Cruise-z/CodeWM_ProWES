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
  private static final int UNIT_SIZE = 25;
  private int x;
  private int y;
  private boolean visible;

  /**
   * Constructor for the Food class.
   * Initializes the food at an invisible state.
   */
  public Food() {
    this.visible = false;
  }

  /**
   * Generates food at a random location on the game board.
   */
  public void generate() {
    // In a real implementation, this would generate a random position
    // For now, we'll place it at a fixed location for simplicity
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
    
    // Simple collision detection based on coordinates
    return (x == snakeHeadX && y == snakeHeadY);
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
   * Checks if the food is currently visible on the board.
   *
   * @return true if the food is visible, false otherwise
   */
  public boolean isVisible() {
    return visible;
  }
}