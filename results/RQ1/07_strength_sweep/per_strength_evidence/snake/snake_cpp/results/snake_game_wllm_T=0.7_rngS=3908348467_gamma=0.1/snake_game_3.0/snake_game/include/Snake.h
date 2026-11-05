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

/// @brief Represents a 2D point coordinate
struct Point {
  int32_t x;
  int32_t y;
};

/// @brief Enum representing possible directions for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Snake entity class that handles movement and growth logic
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Sets the snake's position
  /// @param position The new position to set
  void SetPosition(const Point& position);

  /// @brief Gets the snake's current position
  /// @return The current position of the snake's head
  Point GetPosition() const;

  /// @brief Gets the snake's current direction
  /// @return The current direction of the snake
  Direction GetDirection() const;

  /// @brief Sets the snake's direction
  /// @param direction The new direction to set
  void SetDirection(Direction direction);

  /// @brief Gets the snake's body segments
  /// @return Vector of points representing the snake's body
  const std::vector<Point>& GetBody() const;

 private:
  /// @brief The snake's body segments, including head
  std::vector<Point> body_;

  /// @brief The current direction of the snake
  Direction direction_;

  /// @brief The snake's current position (head position)
  Point position_;
};

#endif  // INCLUDE_SNAKE_H_