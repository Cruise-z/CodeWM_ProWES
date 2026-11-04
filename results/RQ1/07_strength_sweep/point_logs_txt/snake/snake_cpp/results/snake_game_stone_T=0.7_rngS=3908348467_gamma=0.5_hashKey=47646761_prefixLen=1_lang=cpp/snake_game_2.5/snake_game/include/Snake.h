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
#include <cstdint>

/// @brief Represents a 2D point
struct Point {
  int32_t x;
  int32_t y;
};

/// @brief Direction of snake movement
enum class Direction : int8_t {
  kUp = 0,
  kDown = 1,
  kLeft = 2,
  kRight = 3
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and length
  Snake();

  /// @brief Moves the snake in the current direction
  void Move();

  /// @brief Grows the snake by one unit
  void Grow();

  /// @brief Sets the snake's position
  /// @param position The new position of the snake's head
  void SetPosition(const Point& position);

  /// @brief Gets the snake's current position
  /// @return The position of the snake's head
  Point GetPosition() const;

  /// @brief Gets the snake's current length
  /// @return The length of the snake
  size_t GetLength() const;

 private:
  /// @brief The snake's body segments
  std::vector<Point> body_;

  /// @brief The direction the snake is currently moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_