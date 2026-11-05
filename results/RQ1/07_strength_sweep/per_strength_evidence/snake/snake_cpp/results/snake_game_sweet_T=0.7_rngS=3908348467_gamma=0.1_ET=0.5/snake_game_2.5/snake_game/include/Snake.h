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

/**
 * @brief Represents the snake in the game.
 * 
 * The snake has a position, direction, and can grow when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance with default position and direction.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * This updates the snake's position based on its direction.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment at the tail.
   * 
   * This is called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Sets the snake's current direction.
   * 
   * @param direction The new direction as a pair of integers (dx, dy).
   */
  void set_direction(std::pair<int, int> direction);

  /**
   * @brief Gets the snake's current direction.
   * 
   * @return The current direction as a pair of integers (dx, dy).
   */
  std::pair<int, int> get_direction() const;

  /**
   * @brief Gets the snake's head position.
   * 
   * @return The head position as a pair of integers (x, y).
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Gets all positions of the snake segments.
   * 
   * @return A vector of pairs representing each segment's position.
   */
  std::vector<std::pair<int, int>> get_positions() const;

 private:
  /// The snake's body segments, where the first element is the head
  std::vector<std::pair<int, int>> positions_;
  
  /// The snake's current direction as (dx, dy)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_