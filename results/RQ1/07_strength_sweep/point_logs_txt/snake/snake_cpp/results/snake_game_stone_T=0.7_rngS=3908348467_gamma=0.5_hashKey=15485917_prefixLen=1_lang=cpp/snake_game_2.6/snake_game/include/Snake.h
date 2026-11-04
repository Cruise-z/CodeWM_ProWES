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
 * @brief Enum representing the four possible directions a snake can move.
 */
enum class Direction : std::int8_t {
    UP = 0,
    RIGHT = 1,
    DOWN = 2,
    LEFT = 3
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a starting position and default direction.
   * 
   * @param start_position The initial position of the snake's head.
   */
  explicit Snake(const std::vector<std::int32_t>& start_position);

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's head position based on its current direction.
   * The body segments follow the head's movement.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return const std::vector<std::int32_t>& Reference to the head position vector.
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Sets the direction the snake should move next.
   * 
   * @param direction The new direction for the snake.
   */
  void set_direction(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return Direction The current direction of the snake.
   */
  Direction get_direction() const;

 private:
  // Snake body segments, where the first element is the head
  std::vector<std::vector<std::int32_t>> body_;
  
  // Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_