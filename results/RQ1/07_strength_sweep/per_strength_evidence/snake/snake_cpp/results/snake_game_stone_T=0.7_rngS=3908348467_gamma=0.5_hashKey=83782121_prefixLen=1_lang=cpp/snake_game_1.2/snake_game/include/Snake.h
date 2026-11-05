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
 * It provides methods to move the snake and grow its body when food is consumed.
 */
class Snake {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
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
   * The tail position is removed, and a new head position is added.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, causing it to grow
   * by one segment at its tail.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The current head position of the snake
   */
  Position GetPosition() const;

  /**
   * @brief Gets the full body position of the snake.
   * 
   * @return std::vector<Position> Vector containing all positions of the snake's body
   */
  std::vector<Position> GetBody() const;

  /**
   * @brief Sets the direction for the snake's next move.
   * 
   * @param dx Change in x coordinate for the next move
   * @param dy Change in y coordinate for the next move
   */
  void SetDirection(int dx, int dy);

 private:
  /// @brief The body segments of the snake, stored as (x, y) coordinates
  std::vector<Position> body_;

  /// @brief The direction the snake is currently moving (dx, dy)
  Position direction_;
};

#endif  // INCLUDE_SNAKE_H_