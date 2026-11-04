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
 * @brief Represents the snake in the game.
 * 
 * This class handles the snake's movement, growth, and position tracking.
 */
class Snake {
 public:
  /// @brief A type alias for a 2D coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Snake object.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's head position based on its current direction.
   * The body segments follow the head position.
   */
  void Move();

  /**
   * @brief Makes the snake grow by one segment.
   * 
   * Increases the snake's length by adding a new segment at the tail.
   */
  void Grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t GetLength() const;

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return Position The coordinates of the snake's head.
   */
  Position GetHeadPosition() const;

  /**
   * @brief Sets the current head position of the snake.
   * 
   * @param position The new head position.
   */
  void SetPosition(const Position& position);

 private:
  /// @brief The snake's body segments, stored as positions.
  std::vector<Position> body_;

  /// @brief The current direction of the snake's movement.
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };

  /// @brief The current movement direction of the snake.
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_