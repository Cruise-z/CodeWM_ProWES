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
#include <utility>

/**
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake at the starting position (10, 10) facing right.
 */
Snake::Snake()
    : position_(10, 10),
      direction_(Direction::RIGHT),
      length_(1) {}

/**
 * @brief Move the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake grows when it consumes food.
 */
void Snake::move() {
  switch (direction_) {
    case Direction::UP:
      position_.second -= 1;
      break;
    case Direction::DOWN:
      position_.second += 1;
      break;
    case Direction::LEFT:
      position_.first -= 1;
      break;
    case Direction::RIGHT:
      position_.first += 1;
      break;
  }
}

/**
 * @brief Grow the snake by adding a new segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
  length_++;
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_position() const {
  return position_;
}

/**
 * @brief Set the direction of the snake.
 * 
 * @param direction The new direction for the snake to move.
 */
void Snake::set_direction(Direction direction) {
  direction_ = direction;
}