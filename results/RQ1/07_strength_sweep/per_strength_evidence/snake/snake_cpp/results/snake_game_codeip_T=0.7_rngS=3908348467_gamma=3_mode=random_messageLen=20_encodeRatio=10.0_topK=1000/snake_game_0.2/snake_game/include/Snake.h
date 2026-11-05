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
using Position = std::pair<int, int>;

/// @brief Snake entity that handles movement and growth logic
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move (e.g., up, down, left, right)
  void move(const std::string& direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void grow();

  /// @brief Gets the current position of the snake's head
  /// @return The head position as a pair of integers
  Position getHeadPosition() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of positions representing the snake body
  std::vector<Position> getPositions() const;

  /// @brief Sets the initial position of the snake
  /// @param position The starting position
  void setPosition(const Position& position);

 private:
  /// @brief The snake's body segments represented as positions
  std::vector<Position> body_;

  /// @brief The direction the snake is currently moving
  std::string direction_;
};

#endif  // INCLUDE_SNAKE_H_