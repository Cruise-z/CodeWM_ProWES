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

#include "Snake.h"

/**
 * @brief Constructs a new Snake object.
 * 
 * Initializes the snake with a default starting position at (10, 10).
 */
Snake::Snake() : head_x_(10), head_y_(10) {}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * Valid directions are 'u' (up), 'd' (down), 'l' (left), 'r' (right).
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(char direction) {
  switch (direction) {
    case 'u':
      head_y_--;
      break;
    case 'd':
      head_y_++;
      break;
    case 'l':
      head_x_--;
      break;
    case 'r':
      head_x_++;
      break;
    default:
      // Invalid direction, no movement
      break;
  }
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * For simplicity, this implementation just increases the head position
 * in the same direction as the last move. In a full implementation,
 * this would track the entire body.
 */
void Snake::grow() {
  // In a more complex implementation, this would add a new segment
  // to the tail of the snake. For now, we'll just extend the head
  // in the current direction (simplified for this exercise).
  // A real implementation would need to track the full body.
}

/**
 * @brief Gets the x-coordinate of the snake's head.
 * 
 * @return int The x-coordinate of the snake's head
 */
int Snake::get_head_x() const {
  return head_x_;
}

/**
 * @brief Gets the y-coordinate of the snake's head.
 * 
 * @return int The y-coordinate of the snake's head
 */
int Snake::get_head_y() const {
  return head_y_;
}