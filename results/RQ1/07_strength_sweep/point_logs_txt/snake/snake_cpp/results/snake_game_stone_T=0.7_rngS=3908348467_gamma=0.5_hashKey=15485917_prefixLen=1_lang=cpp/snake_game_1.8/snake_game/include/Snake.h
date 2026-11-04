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
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  /// @param initial_position Initial head position of the snake
  explicit Snake(const Point& initial_position);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return Number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the head position of the snake
  /// @return Current head position
  Point GetHead() const;

  /// @brief Gets all body segments of the snake
  /// @return Vector of all body positions
  std::vector<Point> GetBody() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Point> body_;

  /// @brief Current direction of the snake's movement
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