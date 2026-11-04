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

/// @brief Represents a 2D coordinate
struct Point {
  int32_t x;
  int32_t y;
  
  /// @brief Default constructor
  Point() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Point(int32_t x, int32_t y) : x(x), y(y) {}
};

/// @brief Direction enumeration for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Snake entity class representing the player's character
class Snake {
 public:
  /// @brief Constructs a snake with initial head position
  /// @param initial_head The starting position of the snake's head
  explicit Snake(const Point& initial_head);

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the head position of the snake
  /// @return The current head position
  Point GetHead() const;

  /// @brief Gets the full body of the snake
  /// @return Vector containing all body segments
  std::vector<Point> GetBody() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Point> body_;
  
  /// @brief Current direction of snake movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_