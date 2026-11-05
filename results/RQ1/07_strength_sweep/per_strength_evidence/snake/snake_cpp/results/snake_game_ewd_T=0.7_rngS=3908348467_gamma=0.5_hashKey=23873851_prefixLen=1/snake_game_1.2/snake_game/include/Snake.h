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
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body when it eats food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake object.
   * 
   * Initializes the snake with a default starting position and direction.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * The snake's body follows behind its head.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * Called when the snake consumes food. Adds a new segment to the end of the snake.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head.
   */
  std::pair<int, int> get_head_position() const;

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return std::pair<int, int> The direction vector (dx, dy) representing the snake's movement direction.
   */
  std::pair<int, int> get_direction() const;

  /**
   * @brief Sets the direction of the snake.
   * 
   * @param dx The change in x coordinate for the new direction.
   * @param dy The change in y coordinate for the new direction.
   */
  void set_direction(int dx, int dy);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body.
   */
  size_t get_length() const;

 private:
  /// @brief The snake's body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  /// @brief The current direction of the snake (dx, dy)
  std::pair<int, int> direction_;

  /// @brief Default starting position for the snake
  static const std::pair<int, int> kDefaultStartPos_;
  
  /// @brief Default starting direction for the snake
  static const std::pair<int, int> kDefaultDirection_;
};

#endif  // INCLUDE_SNAKE_H_