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
enum class Direction : int8_t {
  UP = 0,
  DOWN = 1,
  LEFT = 2,
  RIGHT = 3
};

/// @brief Position struct to represent coordinates
struct Position {
  int16_t x;
  int16_t y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Parameterized constructor
  Position(int16_t x, int16_t y) : x(x), y(y) {}
};

/// @brief Snake entity class that manages snake movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial head position
  /// @param initial_head_position The starting position of the snake's head
  explicit Snake(const Position& initial_head_position);

  /// @brief Moves the snake one step in the current direction
  void move();

  /// @brief Makes the snake grow by adding a new segment at the tail
  void grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  uint16_t get_length() const;

  /// @brief Gets the current head position of the snake
  /// @return The position of the snake's head
  Position get_head() const;

  /// @brief Gets the current body positions of the snake
  /// @return A vector of positions representing the snake's body
  std::vector<Position> get_body() const;

  /// @brief Sets the direction for the snake to move
  /// @param direction The new direction for the snake
  void set_direction(Direction direction);

  /// @brief Gets the current direction of the snake
  /// @return The current direction of the snake
  Direction get_direction() const;

 private:
  /// @brief The body segments of the snake, where index 0 is the head
  std::vector<Position> body_;

  /// @brief The current direction the snake is moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_