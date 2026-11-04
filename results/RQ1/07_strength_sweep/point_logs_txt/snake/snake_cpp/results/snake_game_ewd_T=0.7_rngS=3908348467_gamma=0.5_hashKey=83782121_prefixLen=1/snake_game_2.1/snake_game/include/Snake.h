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
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It provides methods to move the snake and grow its body when consuming food.
 */
class Snake {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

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
   * The tail segment is removed, and a new head segment is added.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * Called when the snake consumes food. Adds a new segment to the tail
   * of the snake's body.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head
   */
  Position get_position() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body
   */
  size_t get_length() const;

 private:
  /// @brief The snake's body segments stored as positions
  std::vector<Position> body_;

  /// @brief The current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_