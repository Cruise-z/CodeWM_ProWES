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
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : x_position_(10),
      y_position_(10),
      length_(3),
      direction_(1) {  // Start moving right
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * This method should be called each game tick to advance the snake's movement.
 */
void Snake::Move() {
  switch (direction_) {
    case 0:  // Up
      y_position_--;
      break;
    case 1:  // Right
      x_position_++;
      break;
    case 2:  // Down
      y_position_++;
      break;
    case 3:  // Left
      x_position_--;
      break;
  }
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. This increases the snake's length
 * by one segment at its tail.
 */
void Snake::Grow() {
  length_++;
}

/**
 * @brief Sets the snake's position.
 * 
 * @param x The x-coordinate of the new position
 * @param y The y-coordinate of the new position
 */
void Snake::SetPosition(int x, int y) {
  x_position_ = x;
  y_position_ = y;
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return int The number of segments in the snake's body
 */
int Snake::GetLength() const {
  return length_;
}