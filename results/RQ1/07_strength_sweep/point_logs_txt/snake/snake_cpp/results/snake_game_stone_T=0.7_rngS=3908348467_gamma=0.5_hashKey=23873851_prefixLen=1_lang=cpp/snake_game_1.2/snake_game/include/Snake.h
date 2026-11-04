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

#include <utility>

/**
 * @brief Enum representing possible directions for snake movement.
 */
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/**
 * @brief Snake entity that manages the snake's position and movement.
 * 
 * The Snake class handles the snake's position, direction, and growth logic.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Construct a new Snake object.
   * 
   * Initializes the snake at the starting position (10, 10) facing right.
   */
  Snake();

  /**
   * @brief Destroy the Snake object.
   */
  ~Snake() = default;

  /**
   * @brief Move the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * The snake grows when it consumes food.
   */
  void move();

  /**
   * @brief Grow the snake by adding a new segment.
   * 
   * Increases the snake's length by adding a new segment at the tail.
   */
  void grow();

  /**
   * @brief Get the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head.
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Set the direction of the snake.
   * 
   * @param direction The new direction for the snake to move.
   */
  void set_direction(Direction direction);

 private:
  // Snake's current position (x, y)
  std::pair<int, int> position_;
  
  // Snake's current direction
  Direction direction_;
  
  // Snake's length
  int length_;
};

#endif  // INCLUDE_SNAKE_H_