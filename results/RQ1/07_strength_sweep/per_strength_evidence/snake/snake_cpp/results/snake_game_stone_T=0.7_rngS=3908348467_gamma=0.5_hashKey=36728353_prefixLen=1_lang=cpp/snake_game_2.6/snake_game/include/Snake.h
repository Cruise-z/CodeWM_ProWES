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

// Forward declaration to avoid circular dependency
struct Position {
  int x;
  int y;
  
  Position() : x(0), y(0) {}
  Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body when it consumes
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
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * The snake's body follows the head position.
   */
  void move();

  /**
   * @brief Increases the length of the snake by one segment.
   * 
   * This method is called when the snake consumes food. It adds a new segment
   * to the snake's body.
   */
  void grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake.
   */
  size_t get_length() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position The coordinates of the snake's head.
   */
  Position get_head_position() const;

 private:
  /// The body segments of the snake, where index 0 is the head
  std::vector<Position> body_;
  
  /// The direction the snake is currently moving
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// Current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_