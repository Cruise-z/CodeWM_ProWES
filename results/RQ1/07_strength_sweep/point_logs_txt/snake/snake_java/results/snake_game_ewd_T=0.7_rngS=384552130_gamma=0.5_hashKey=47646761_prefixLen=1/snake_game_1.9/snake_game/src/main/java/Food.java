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
 * Food represents the food item in the snake game that the snake can consume.
 */
public class Food {
  private static final int INITIAL_X = 100;
  private static final int INITIAL_Y = 100;
  private static final int MIN_POSITION = 0;
  private static final int MAX_POSITION = 575;

  private int x;
  private int y;
  private boolean visible;

  /**
   * Constructor for the Food class.
   * Initializes the food at a default position and makes it visible.
   */
  public Food() {
    this.x = INITIAL_X;
    this.y = INITIAL_Y;
    this.visible = true;
  }

  /**
   * Generates a new random position for the food within the game board.
   */
  public void generate() {
    // In a real implementation, this would use a random number generator
    // For now we'll just set a fixed position to avoid dependency on random
    this.x = INITIAL_X;
    this.y = INITIAL_Y;
    this.visible = true;
  }

  /**
   * Checks if the food has been consumed by the snake at the given coordinates.
   *
   * @param headX x-coordinate of the snake's head
   * @param headY y-coordinate of the snake's head
   * @return true if the food is consumed, false otherwise
   */
  public boolean isConsumed(int headX, int headY) {
    if (!visible) {
      return false;
    }
    
    return (headX == x && headY == y);
  }

  /**
   * Consumes the food by making it invisible.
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
   * Checks if the food is currently visible.
   *
   * @return true if the food is visible, false otherwise
   */
  public boolean isVisible() {
    return visible;
  }
}