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
   * Updates the snake's position based on its current direction.
   */
  void move();

  /**
   * @brief Makes the snake grow by adding a new segment at the tail.
   * 
   * This is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Sets the snake's position.
   * 
   * @param position The new position as (x, y) coordinates.
   */
  void SetPosition(const std::pair<int, int>& position);

  /**
   * @brief Gets the snake's current position.
   * 
   * @return The current position as (x, y) coordinates.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Gets the snake's body segments.
   * 
   * @return A vector of positions representing each segment of the snake's body.
   */
  std::vector<std::pair<int, int>> GetBody() const;

 private:
  // Snake body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;
  
  // Current direction of movement (1, 0) = right, (-1, 0) = left, (0, 1) = up, (0, -1) = down
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_