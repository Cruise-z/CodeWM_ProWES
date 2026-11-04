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
 * @brief Enum representing the possible directions the snake can move.
 */
enum class Direction : int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * This class manages the snake's position, direction, and growth mechanics.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting position and default direction.
   * 
   * @param initial_position The starting position of the snake as [x, y].
   */
  explicit Snake(const std::vector<std::int32_t>& initial_position);

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   */
  void move();

  /**
   * @brief Changes the direction of the snake.
   * 
   * @param direction The new direction to set for the snake.
   */
  void set_direction(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return The current direction of the snake.
   */
  Direction get_direction() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The position of the snake's head as [x, y].
   */
  std::vector<std::int32_t> get_position() const;

  /**
   * @brief Makes the snake grow by one segment.
   * 
   * This method should be called when the snake consumes food.
   */
  void grow();

 private:
  std::vector<std::int32_t> position_;  //!< The current position of the snake's head
  Direction direction_;                 //!< The current direction the snake is moving
  std::vector<std::vector<std::int32_t>> body_; //!< The full body segments of the snake
};

#endif  // INCLUDE_SNAKE_H_