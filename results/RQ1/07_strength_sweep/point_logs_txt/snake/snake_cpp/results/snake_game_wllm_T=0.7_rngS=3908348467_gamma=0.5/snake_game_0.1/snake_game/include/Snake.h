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
using Position = std::pair<int, int>;

/// @brief Snake entity class that handles movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's current position
  /// @param position New position to set
  void SetPosition(const Position& position);

  /// @brief Gets the snake's current position
  /// @return Current position of the snake's head
  Position GetPosition() const;

  /// @brief Gets the snake's body segments
  /// @return Vector of positions representing the snake's body
  const std::vector<Position>& GetBody() const;

  /// @brief Sets the snake's direction
  /// @param direction New direction to set
  void SetDirection(Direction direction);

  /// @brief Gets the snake's current direction
  /// @return Current direction of the snake
  Direction GetDirection() const;

 private:
  /// @brief The snake's body segments, where index 0 is the head
  std::vector<Position> body_;

  /// @brief The snake's current direction of movement
  Direction direction_;

  /// @brief Default initial position for the snake
  static const Position kDefaultPosition;

  /// @brief Default initial direction for the snake
  static const Direction kDefaultDirection;
};

#endif  // INCLUDE_SNAKE_H_