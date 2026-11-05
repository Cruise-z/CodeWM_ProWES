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

/// @brief Direction enumeration for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Point structure to represent coordinates
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object with initial position
  explicit Snake(const Point& initial_position = Point(0, 0));

  /// @brief Move the snake in the specified direction
  void Move(Direction direction);

  /// @brief Grow the snake by adding a segment at the tail
  void Grow();

  /// @brief Get the current position of the snake's head
  Point GetHeadPosition() const;

  /// @brief Get the length of the snake
  size_t GetLength() const;

  /// @brief Set the snake's position (for testing purposes)
  void SetPosition(const Point& position);

 private:
  /// @brief Vector to store snake segments
  std::vector<Point> segments_;

  /// @brief Current direction of the snake
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_