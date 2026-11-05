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

#include <vector>
#include "Map.h"

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It encapsulates the snake's body segments and provides methods for updating
 * its state based on game rules.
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
   * @brief Moves the snake in the current direction.
   * 
   * Updates the snake's position by adding a new head segment and removing
   * the tail segment, unless the snake is growing.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment.
   * 
   * Increases the snake's length by one segment. This typically happens
   * when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body.
   */
  size_t get_length() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head segment.
   */
  Position get_head_position() const;

  /**
   * @brief Sets the direction for the snake's next move.
   * 
   * @param direction The new direction for the snake.
   */
  void set_direction(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return Direction The direction the snake is currently moving.
   */
  Direction get_direction() const;

 private:
  std::vector<Position> body_;  ///< The snake's body segments
  Direction direction_;         ///< The snake's current movement direction
  static constexpr size_t kDefaultLength = 1;  ///< Default snake length
};

#endif  // INCLUDE_SNAKE_H_