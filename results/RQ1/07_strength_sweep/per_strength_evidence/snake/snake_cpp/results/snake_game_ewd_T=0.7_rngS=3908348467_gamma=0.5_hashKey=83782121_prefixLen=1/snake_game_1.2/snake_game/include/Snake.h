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
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It provides methods to move the snake and grow its body when food is consumed.
 */
class Snake {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;
  
  /// @brief Type alias for a vector of positions representing the snake body
  using Body = std::vector<Position>;

  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's body by adding a new head position and removing the tail.
   * The direction of movement is determined by the internal direction state.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the entire body of the snake.
   * 
   * @return Body A vector containing all positions of the snake segments
   */
  Body GetBody() const;

 private:
  /// @brief The body of the snake represented as a vector of positions
  Body body_;

  /// @brief Current direction of the snake's movement
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };
  
  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_