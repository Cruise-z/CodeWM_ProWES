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
#include <utility>

namespace snake_game {

/**
 * @brief Represents the snake entity in the game, handling movement and growth.
 */
class Snake {
 public:
  // Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Snake object with default initial state.
   */
  Snake();

  /**
   * @brief Moves the snake in the current direction.
   * 
   * @param direction The direction to move (e.g., up, down, left, right).
   */
  void move(const Position& direction);

  /**
   * @brief Increases the length of the snake by one segment.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The head position as a pair of integers.
   */
  Position get_head_position() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake.
   */
  size_t get_length() const;

  /**
   * @brief Sets the initial position of the snake.
   * 
   * @param position The starting position for the snake.
   */
  void set_position(const Position& position);

 private:
  // Snake body segments represented as positions
  std::vector<Position> body_;
  
  // Current direction of movement
  Position direction_;
};

}  // namespace snake_game

#endif  // INCLUDE_SNAKE_H_