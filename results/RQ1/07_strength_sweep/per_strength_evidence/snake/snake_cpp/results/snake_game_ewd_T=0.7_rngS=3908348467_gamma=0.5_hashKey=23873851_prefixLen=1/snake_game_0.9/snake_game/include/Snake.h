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
#include "Map.h"

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth.
 * It provides methods for moving the snake and growing its body when it
 * consumes food.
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
   * The tail segment is removed, and a new head segment is added
   * in the direction of movement.
   */
  void Move();

  /**
   * @brief Grows the snake by adding a new segment to its body.
   * 
   * This method is typically called when the snake consumes food.
   * The new segment is added to the end of the snake's body.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::vector<int> The x,y coordinates of the snake's head.
   */
  std::vector<int> GetHeadPosition() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return size_t The number of segments in the snake's body.
   */
  size_t GetLength() const;

  /**
   * @brief Sets the direction the snake will move in the next step.
   * 
   * @param direction The new direction for the snake (e.g., UP, DOWN, LEFT, RIGHT).
   */
  void SetDirection(int direction);

 private:
  // Snake body segments represented as [x, y] coordinates
  std::vector<std::vector<int>> body_;
  
  // Current direction of movement (1=UP, 2=DOWN, 3=LEFT, 4=RIGHT)
  int direction_;
  
  // Default starting position
  static const std::vector<int> kDefaultStartPos_;
  
  // Default starting length
  static const size_t kDefaultLength_;
};

#endif  // INCLUDE_SNAKE_H_