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
 * @brief Snake class represents the snake entity in the game.
 *
 * This class manages the snake's position, movement, and growth behavior.
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object.
   *
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Move the snake in the current direction.
   *
   * Updates the snake's position based on its current direction.
   */
  void Move();

  /**
   * @brief Grow the snake by one segment.
   *
   * Increases the snake's length by adding a new segment at the tail.
   */
  void Grow();

  /**
   * @brief Get the current length of the snake.
   *
   * @return int The number of segments in the snake.
   */
  int GetLength() const;

 private:
  /// The current length of the snake
  int length_;
};

#endif  // INCLUDE_SNAKE_H_