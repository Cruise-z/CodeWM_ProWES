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
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and size.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default position, direction, and size.
   */
  Snake();

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's position based on its current direction.
   * The snake's body follows the head position.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * Increases the snake's length by one segment, typically called
   * when the snake consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::vector<int> The x,y coordinates of the snake's head.
   */
  std::vector<int> GetPosition() const;

  /**
   * @brief Sets the position of the snake's head.
   * 
   * @param position The new position as a vector of x,y coordinates.
   */
  void SetPosition(const std::vector<int>& position);

 private:
  // Snake properties
  std::vector<std::vector<int>> body_;  ///< Body segments of the snake
  std::vector<int> direction_;          ///< Current movement direction (x, y)
  static constexpr int kDefaultSize = 3;///< Default initial size of the snake
  static constexpr int kDefaultX = 10;  ///< Default initial x position
  static constexpr int kDefaultY = 10;  ///< Default initial y position
};

#endif  // INCLUDE_SNAKE_H_