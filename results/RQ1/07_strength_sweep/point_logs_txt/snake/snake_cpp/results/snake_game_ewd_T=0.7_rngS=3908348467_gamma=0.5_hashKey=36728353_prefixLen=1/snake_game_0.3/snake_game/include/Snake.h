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
#include "Map.h"

/// @brief Direction of snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Position on the game map
struct Position {
  int x;
  int y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Constructor with coordinates
  Position(int x, int y) : x(x), y(y) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object
  Snake();

  /// @brief Move the snake one step in its current direction
  void move();

  /// @brief Grow the snake by one segment
  void grow();

  /// @brief Set the direction of the snake
  /// @param direction New direction for the snake
  void setDirection(Direction direction);

  /// @brief Get the current direction of the snake
  /// @return Current direction
  Direction getDirection() const;

  /// @brief Get the position of the snake's head
  /// @return Head position
  Position getHeadPosition() const;

  /// @brief Get the length of the snake
  /// @return Length of the snake
  size_t getLength() const;

  /// @brief Set the position of the snake's head
  /// @param position New head position
  void setPosition(const Position& position);

 private:
  /// @brief Snake body segments
  std::vector<Position> body_;

  /// @brief Current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_