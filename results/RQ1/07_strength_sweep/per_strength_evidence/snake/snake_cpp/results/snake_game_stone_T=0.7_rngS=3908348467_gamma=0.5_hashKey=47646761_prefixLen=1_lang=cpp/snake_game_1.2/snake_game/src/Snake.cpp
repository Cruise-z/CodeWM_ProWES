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
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * @param initial_position The starting position of the snake.
 */
Snake::Snake(const std::vector<std::int32_t>& initial_position)
    : direction_(Direction::RIGHT) {
  // Initialize snake body with single segment at initial position
  body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the current direction.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::move(Direction direction) {
  // Store current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head[1] -= 1;
      break;
    case Direction::DOWN:
      head[1] += 1;
      break;
    case Direction::LEFT:
      head[0] -= 1;
      break;
    case Direction::RIGHT:
      head[0] += 1;
      break;
  }
  
  // Add new head position to front of body
  body_.insert(body_.begin(), head);
  
  // Update direction
  direction_ = direction;
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * Adds a new segment to the end of the snake.
 */
void Snake::grow() {
  // Get the tail position
  auto tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head as a vector [x, y].
 */
const std::vector<std::int32_t>& Snake::get_position() const {
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
std::size_t Snake::get_length() const {
  return body_.size();
}