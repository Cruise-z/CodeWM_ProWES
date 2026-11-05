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
 * @brief Direction enumeration for snake movement.
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/**
 * @brief Represents a point in 2D space.
 */
using Point = std::pair<int, int>;

/**
 * @brief Snake entity class.
 * 
 * This class manages the snake's position, growth, and movement.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param initial_position The starting position of the snake's head.
   */
  explicit Snake(const Point& initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by moving its head one step in the given
   * direction. The body follows the head's movement.
   * 
   * @param direction The direction to move the snake.
   */
  void Move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The position of the snake's head as a Point.
   */
  Point GetHeadPosition() const;

  /**
   * @brief Gets all segments of the snake's body.
   * 
   * @return A vector containing all positions of the snake's body segments.
   */
  std::vector<Point> GetBody() const;

 private:
  /// The snake's body segments, where the first element is the head
  std::vector<Point> body_;
};

#endif  // INCLUDE_SNAKE_H_