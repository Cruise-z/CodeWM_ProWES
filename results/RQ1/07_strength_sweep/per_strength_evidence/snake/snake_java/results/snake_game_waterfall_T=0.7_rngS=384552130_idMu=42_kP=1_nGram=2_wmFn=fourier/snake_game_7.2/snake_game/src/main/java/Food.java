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
 * Food entity that manages food generation and consumption.
 */
public class Food {
  private int x;
  private int y;
  private final int boardWidth;
  private final int boardHeight;
  private final int unitSize;
  private boolean eaten;

  /**
   * Initializes the food with board dimensions and unit size.
   *
   * @param boardWidth the width of the game board
   * @param boardHeight the height of the game board
   * @param unitSize the size of each unit on the board
   */
  public Food(int boardWidth, int boardHeight, int unitSize) {
    this.boardWidth = boardWidth;
    this.boardHeight = boardHeight;
    this.unitSize = unitSize;
    this.eaten = true; // Initially marked as eaten so it will be generated on first call
    generate();
  }

  /**
   * Generates a new food item at a random location.
   */
  public void generate() {
    // Generate random coordinates within the board boundaries
    x = (int) (Math.random() * (boardWidth / unitSize));
    y = (int) (Math.random() * (boardHeight / unitSize));
    eaten = false;
  }

  /**
   * Checks if the food has been eaten by the snake.
   *
   * @param headX the x-coordinate of the snake's head
   * @param headY the y-coordinate of the snake's head
   * @return true if the food is eaten, false otherwise
   */
  public boolean isEaten(int headX, int headY) {
    if (eaten) {
      return false;
    }
    return (x == headX && y == headY);
  }

  /**
   * Marks the food as consumed.
   */
  public void consume() {
    eaten = true;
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
}