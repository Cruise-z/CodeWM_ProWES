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
  /// @brief Constructs a new Snake instance with initial position
  Snake();

  /// @brief Moves the snake in the specified direction
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's head position
  void SetPosition(const Point& position);

  /// @brief Gets the snake's head position
  Point GetHeadPosition() const;

  /// @brief Gets the snake's body segments
  const std::vector<Point>& GetBody() const;

  /// @brief Checks if the snake has collided with itself
  bool HasCollisionWithSelf() const;

 private:
  /// @brief Vector storing the snake's body segments
  std::vector<Point> body_;

  /// @brief Current direction of the snake
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_