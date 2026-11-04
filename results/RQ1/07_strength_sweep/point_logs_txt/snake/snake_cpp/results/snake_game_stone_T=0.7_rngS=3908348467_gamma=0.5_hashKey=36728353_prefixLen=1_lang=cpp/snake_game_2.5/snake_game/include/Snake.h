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

/**
 * @brief Represents a 2D position in the game grid.
 */
struct Position {
  int x;
  int y;
  
  Position() : x(0), y(0) {}
  Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake has a body consisting of multiple segments and can move
 * in four directions (up, down, left, right). It grows when it consumes
 * food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake in its current direction.
   * 
   * Updates the snake's body positions by shifting each segment
   * to the position of the previous segment, and moves the head
   * in the current direction.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment.
   * 
   * The new segment is added at the tail position, effectively
   * increasing the snake's length.
   */
  void grow();

  /**
   * @brief Gets the current head position of the snake.
   * 
   * @return Position The coordinates of the snake's head.
   */
  Position get_head_position() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body.
   */
  size_t get_length() const;

 private:
  /// The body segments of the snake, stored as positions
  std::vector<Position> body_;
  
  /// The current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_