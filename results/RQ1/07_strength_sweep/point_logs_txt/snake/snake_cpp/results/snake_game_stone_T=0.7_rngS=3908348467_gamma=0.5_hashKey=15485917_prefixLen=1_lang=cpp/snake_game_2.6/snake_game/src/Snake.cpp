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
 * Initializes the snake with a starting position and default direction.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(const std::vector<std::int32_t>& start_position)
    : direction_(Direction::RIGHT) {
  // Initialize snake body with just the head at the start position
  body_.push_back(start_position);
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The body segments follow the head's movement.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head[1] -= 1;
      break;
    case Direction::RIGHT:
      head[0] += 1;
      break;
    case Direction::DOWN:
      head[1] += 1;
      break;
    case Direction::LEFT:
      head[0] -= 1;
      break;
  }
  
  // Insert new head position at the beginning
  body_.insert(body_.begin(), head);
  
  // Remove the last segment (tail) to maintain snake length
  // unless we're growing, which is handled separately
  if (!body_.empty()) {
    body_.pop_back();
  }
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current tail position
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return const std::vector<std::int32_t>& Reference to the head position vector.
 */
const std::vector<std::int32_t>& Snake::get_position() const {
  if (body_.empty()) {
    static const std::vector<std::int32_t> empty_pos = {0, 0};
    return empty_pos;
  }
  return body_.front();
}

/**
 * @brief Sets the direction the snake should move next.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(Direction direction) {
  // Prevent 180-degree turns (can't go directly opposite)
  if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
      (direction_ == Direction::DOWN && direction == Direction::UP) ||
      (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
    return;
  }
  
  direction_ = direction;
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction The current direction of the snake.
 */
Direction Snake::get_direction() const {
  return direction_;
}