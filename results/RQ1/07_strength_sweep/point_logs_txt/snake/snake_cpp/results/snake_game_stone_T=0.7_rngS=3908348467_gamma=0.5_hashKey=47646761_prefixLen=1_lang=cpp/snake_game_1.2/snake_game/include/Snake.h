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

/**
 * @brief Direction enumeration for snake movement.
 */
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * This class handles the snake's position, movement, and growth mechanics.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * @param initial_position The starting position of the snake.
   */
  explicit Snake(const std::vector<std::int32_t>& initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position based on the current direction.
   * 
   * @param direction The direction to move the snake.
   */
  void move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment.
   * 
   * Adds a new segment to the end of the snake.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The position of the snake's head as a vector [x, y].
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake.
   */
  std::size_t get_length() const;

 private:
  // Snake body segments represented as [x, y] positions
  std::vector<std::vector<std::int32_t>> body_;
  
  // Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_