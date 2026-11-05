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

/// @brief Direction enumeration for snake movement
enum class Direction : int8_t {
  UP = 0,
  DOWN = 1,
  LEFT = 2,
  RIGHT = 3
};

/// @brief Represents the snake in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(const std::vector<int16_t>& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current position of the snake's head
  /// @return Vector containing x and y coordinates
  const std::vector<int16_t>& GetPosition() const;

  /// @brief Gets the entire body of the snake
  /// @return Vector of vectors containing all positions
  const std::vector<std::vector<int16_t>>& GetBody() const;

 private:
  /// @brief The body of the snake, where index 0 is the head
  std::vector<std::vector<int16_t>> body_;

  /// @brief The direction the snake is currently moving
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_