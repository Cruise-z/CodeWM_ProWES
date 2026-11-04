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

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's position
  /// @param position The new position
  void SetPosition(const Point& position);

  /// @brief Gets the snake's current position
  /// @return The current position
  Point GetPosition() const;

  /// @brief Gets the snake's body segments
  /// @return Vector of body segments
  const std::vector<Point>& GetBody() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool CheckSelfCollision() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Point> body_;

  /// @brief The current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_