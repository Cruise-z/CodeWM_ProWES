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

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  /// @param initial_position The starting position of the snake's head
  explicit Snake(const Point& initial_position);

  /// @brief Moves the snake in the current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the current position of the snake's head
  /// @return The head position as a Point
  Point GetHeadPosition() const;

  /// @brief Gets all positions of the snake segments
  /// @return Vector of Points representing each segment
  std::vector<Point> GetSegments() const;

 private:
  /// @brief The segments of the snake, stored as points
  std::vector<Point> segments_;

  /// @brief The current direction of the snake's movement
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