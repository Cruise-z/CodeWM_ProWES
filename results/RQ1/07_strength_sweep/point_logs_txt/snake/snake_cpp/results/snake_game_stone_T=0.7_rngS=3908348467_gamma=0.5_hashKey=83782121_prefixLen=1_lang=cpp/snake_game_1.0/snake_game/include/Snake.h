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
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It provides methods to move the snake in different directions and to grow
 * when it consumes food.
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
   * The snake grows when it consumes food, so this method handles both
   * movement and growth logic.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment.
   * 
   * This method is called when the snake consumes food, causing it to
   * increase in length. The new segment is added at the tail position.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Gets the full body positions of the snake.
   * 
   * @return std::vector<std::pair<int, int>> Vector containing all body segment positions.
   */
  std::vector<std::pair<int, int>> GetBody() const;

 private:
  // Snake body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  // Current direction of movement (0: up, 1: right, 2: down, 3: left)
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_