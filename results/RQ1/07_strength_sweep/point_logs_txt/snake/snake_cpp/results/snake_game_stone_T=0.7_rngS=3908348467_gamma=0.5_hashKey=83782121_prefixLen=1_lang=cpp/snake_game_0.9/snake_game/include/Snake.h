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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It provides methods for moving the snake and growing its body when it eats food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * This method should be called each game tick to advance the snake's movement.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * Called when the snake consumes food. This increases the snake's length
   * by one segment at its tail.
   */
  void Grow();

  /**
   * @brief Sets the snake's position.
   * 
   * @param x The x-coordinate of the new position
   * @param y The y-coordinate of the new position
   */
  void SetPosition(int x, int y);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return int The number of segments in the snake's body
   */
  int GetLength() const;

 private:
  /// Current x position of the snake's head
  int x_position_;
  
  /// Current y position of the snake's head
  int y_position_;
  
  /// Length of the snake
  int length_;
  
  /// Direction the snake is currently moving (0=up, 1=right, 2=down, 3=left)
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_