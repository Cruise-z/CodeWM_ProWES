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
 * The Snake class manages the snake's position, growth, and movement
 * within the game environment.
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
   */
  void move();

  /**
   * @brief Increases the snake's length by one segment.
   * 
   * Called when the snake consumes food to grow longer.
   */
  void grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake
   */
  size_t get_length() const;

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x,y coordinates of the snake's head
   */
  std::pair<int, int> get_head_position() const;

 private:
  static constexpr int kDefaultX = 10;    ///< Default X coordinate for snake start
  static constexpr int kDefaultY = 10;    ///< Default Y coordinate for snake start
  static constexpr int kDefaultLength = 1;///< Default initial length of snake
  
  std::vector<std::pair<int, int>> segments_; ///< Vector storing snake segment positions
  std::pair<int, int> direction_;            ///< Current movement direction of snake
};

#endif  // INCLUDE_SNAKE_H_