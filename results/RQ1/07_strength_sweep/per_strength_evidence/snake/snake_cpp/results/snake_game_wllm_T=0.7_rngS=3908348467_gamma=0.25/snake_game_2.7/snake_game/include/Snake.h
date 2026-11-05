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

// Forward declaration
struct Point;

/**
 * @brief Direction enumeration for snake movement
 */
enum class Direction : int8_t {
  kUp = 0,
  kDown = 1,
  kLeft = 2,
  kRight = 3
};

/**
 * @brief Represents a point in 2D space
 */
struct Point {
  int32_t x;
  int32_t y;
  
  // Default constructor
  Point() : x(0), y(0) {}
  
  // Parameterized constructor
  Point(int32_t x_val, int32_t y_val) : x(x_val), y(y_val) {}
  
  // Equality operator
  bool operator==(const Point& other) const {
    return x == other.x && y == other.y;
  }
};

/**
 * @brief Snake entity class
 * 
 * Manages the snake's position, direction, and growth behavior.
 * Handles movement logic and provides access to current head position.
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object
   * 
   * @param initial_pos Initial position of the snake's head
   * @param initial_length Initial length of the snake (minimum 1)
   */
  explicit Snake(const Point& initial_pos, uint32_t initial_length = 1);

  /**
   * @brief Move the snake one step in its current direction
   * 
   * Updates the snake's position by moving its head one unit in the current
   * direction. The tail segment is removed unless the snake grows.
   */
  void Move();

  /**
   * @brief Grow the snake by one segment
   * 
   * Increases the snake's length by adding a new segment at the tail.
   * This should be called when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Set the direction of the snake
   * 
   * Changes the direction the snake will move on the next call to Move().
   * Does not validate whether the new direction is opposite to current.
   * 
   * @param direction New direction for the snake
   */
  void SetDirection(Direction direction);

  /**
   * @brief Get the current head position of the snake
   * 
   * @return Point representing the head position
   */
  Point GetHead() const;

  /**
   * @brief Get the current length of the snake
   * 
   * @return uint32_t representing the number of segments
   */
  uint32_t GetLength() const;

 private:
  // Snake body segments stored from head to tail
  std::vector<Point> body_;
  
  // Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_