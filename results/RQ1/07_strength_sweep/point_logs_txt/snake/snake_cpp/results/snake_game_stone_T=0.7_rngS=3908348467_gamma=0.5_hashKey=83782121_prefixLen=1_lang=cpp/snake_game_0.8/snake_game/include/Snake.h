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
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It provides methods to move the snake and grow its body when food is consumed.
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
   * This method should be called regularly to animate the snake.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment.
   * 
   * Called when the snake consumes food. This increases the snake's length
   * by adding a new segment at the tail.
   */
  void Grow();

 private:
  // Snake properties
  int length_;
  int x_position_;
  int y_position_;
  int direction_;  // 0: up, 1: right, 2: down, 3: left
};

#endif  // INCLUDE_SNAKE_H_