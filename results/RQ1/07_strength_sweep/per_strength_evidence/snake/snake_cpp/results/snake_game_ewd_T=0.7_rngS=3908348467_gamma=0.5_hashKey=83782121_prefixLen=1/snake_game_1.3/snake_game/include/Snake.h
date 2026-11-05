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
  
  /// @brief Type alias for a list of positions representing the snake body
  using Body = std::vector<Position>;

  /**
   * @brief Constructs a new Snake instance with default starting position.
   * 
   * Initializes the snake with a default starting position at (0, 0).
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position by moving its head one unit forward
   * in the current direction while maintaining the body segments.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * Increases the snake's length by appending a new segment to the tail
   * when food is consumed.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The current head position of the snake
   */
  Position GetHeadPosition() const;

  /**
   * @brief Gets the complete body of the snake.
   * 
   * @return Body The vector containing all positions of the snake's body segments
   */
  Body GetBody() const;

  /**
   * @brief Sets the direction of the snake's movement.
   * 
   * @param dx Change in x-coordinate for the next move
   * @param dy Change in y-coordinate for the next move
   */
  void SetDirection(int dx, int dy);

 private:
  /// @brief Current body segments of the snake
  Body body_;

  /// @brief Direction vector for movement (dx, dy)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_