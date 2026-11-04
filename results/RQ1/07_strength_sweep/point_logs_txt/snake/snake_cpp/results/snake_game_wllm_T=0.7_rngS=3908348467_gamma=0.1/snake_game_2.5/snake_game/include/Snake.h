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
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It provides methods to move the snake and grow its body when consuming food.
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
   * Updates the snake's body positions by shifting them forward and adding
   * a new head position based on the current direction.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is called when the snake consumes food, extending its body
   * by one segment.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return A pair representing the x and y coordinates of the head.
   */
  const std::pair<int, int>& get_head_position() const;

  /**
   * @brief Gets the current positions of all segments of the snake.
   * 
   * @return A vector of pairs representing the x and y coordinates of each segment.
   */
  const std::vector<std::pair<int, int>>& get_body_positions() const;

  /**
   * @brief Sets the direction for the snake's next move.
   * 
   * @param dx The change in x coordinate for the next move.
   * @param dy The change in y coordinate for the next move.
   */
  void set_direction(int dx, int dy);

 private:
  // Snake body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Direction of movement (delta x, delta y)
  std::pair<int, int> direction_;
  
  // Default starting position
  static constexpr int kDefaultStartX = 10;
  static constexpr int kDefaultStartY = 10;
  
  // Default starting length
  static constexpr int kDefaultLength = 3;
  
  // Default movement direction (right)
  static constexpr int kDefaultDirectionX = 1;
  static constexpr int kDefaultDirectionY = 0;
};

#endif  // INCLUDE_SNAKE_H_