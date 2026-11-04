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

/// @brief Represents a point in 2D space
using Point = std::pair<int, int>;

/// @brief Snake entity class that handles movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Increases the snake's length by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's current position
  /// @param position New position as a pair of integers (x, y)
  void SetPosition(const Point& position);

  /// @brief Gets the snake's current position
  /// @return Current position as a pair of integers (x, y)
  Point GetPosition() const;

  /// @brief Gets the snake's body segments
  /// @return Vector of points representing each segment of the snake's body
  std::vector<Point> GetBody() const;

  /// @brief Sets the snake's direction
  /// @param direction New direction to move in
  void SetDirection(Direction direction);

  /// @brief Gets the snake's current direction
  /// @return Current direction of movement
  Direction GetDirection() const;

 private:
  /// @brief The snake's body segments represented as points
  std::vector<Point> body_;

  /// @brief The current direction of snake movement
  Direction direction_;

  /// @brief The current position of the snake's head
  Point head_position_;
};

#endif  // INCLUDE_SNAKE_H_