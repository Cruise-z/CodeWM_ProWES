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
 * @brief Constructs a new Snake object.
 * 
 * @param initial_position The starting position of the snake.
 */
Snake::Snake(const std::vector<std::int32_t>& initial_position)
    : direction_(Direction::RIGHT) {
  // Initialize snake body with single segment at initial position
  body_.push_back(initial_position);
}

/**
 * @brief Moves the snake in the current direction.
 * 
 * Updates the snake's position based on its current direction.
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
  
  // Insert new head position at beginning of body
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (unless snake is growing)
  // Note: In a real implementation, this would be handled differently
  // when the snake grows after eating food
  if (body_.size() > 1) {
    body_.pop_back();
  }
}

/**
 * @brief Increases the length of the snake.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::grow() {
  // Simply add another segment at the tail position
  // In a more complex implementation, this might involve tracking
  // the last segment that was removed during movement
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::vector<std::int32_t> The x,y coordinates of the snake's head.
 */
const std::vector<std::int32_t>& Snake::get_position() const {
  if (body_.empty()) {
    static const std::vector<std::int32_t> empty_pos = {0, 0};
    return empty_pos;
  }
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return std::size_t The number of segments in the snake.
 */
std::size_t Snake::get_length() const {
  return body_.size();
}

/**
 * @brief Sets the direction of the snake.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(Direction direction) {
  // Prevent 180-degree turns (can't reverse direction directly)
  // This is a simple implementation - in a full game, you'd want to 
  // queue the direction change for the next move
  if ((direction_ == Direction::UP && direction != Direction::DOWN) ||
      (direction_ == Direction::DOWN && direction != Direction::UP) ||
      (direction_ == Direction::LEFT && direction != Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && direction != Direction::LEFT)) {
    direction_ = direction;
  }
}

/**
 * @brief Gets the current direction of the snake.
 * 
 * @return Direction The current direction of the snake.
 */
Direction Snake::get_direction() const {
  return direction_;
}