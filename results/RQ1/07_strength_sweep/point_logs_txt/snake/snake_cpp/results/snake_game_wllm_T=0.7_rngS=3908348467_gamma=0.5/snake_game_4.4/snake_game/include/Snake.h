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

/// @brief Direction enum for snake movement
enum class Direction : uint8_t {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Position struct to represent coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Parameterized constructor
  Position(int x, int y) : x(x), y(y) {}
};

/// @brief Snake entity class that handles movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given position
  /// @param initial_position The starting position of the snake
  explicit Snake(const Position& initial_position);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void move(Direction direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  std::size_t get_length() const;

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  Position get_head() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of positions representing the snake's body
  std::vector<Position> get_body() const;

 private:
  /// @brief Vector storing all positions of the snake's body
  std::vector<Position> body_;

  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_