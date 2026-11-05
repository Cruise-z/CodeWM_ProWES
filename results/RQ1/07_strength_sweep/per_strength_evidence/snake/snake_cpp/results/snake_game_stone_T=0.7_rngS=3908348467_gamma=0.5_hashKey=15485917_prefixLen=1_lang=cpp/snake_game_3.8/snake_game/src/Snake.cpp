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

/**
 * @brief Constructs a new Snake instance.
 * 
 * @param initial_position The starting position of the snake.
 */
Snake::Snake(const Position& initial_position)
    : direction_(Direction::RIGHT) {
  body_.push_back(initial_position);
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body positions based on its current direction.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position new_head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      new_head.second -= 1;
      break;
    case Direction::DOWN:
      new_head.second += 1;
      break;
    case Direction::LEFT:
      new_head.first -= 1;
      break;
    case Direction::RIGHT:
      new_head.first += 1;
      break;
  }

  // Shift all body segments forward
  body_.insert(body_.begin(), new_head);
  
  // Remove the last segment (tail)
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::GetLength() const {
  return body_.size();
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return Position The coordinates of the snake's head.
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets all positions occupied by the snake.
 * 
 * @return std::vector<Position> Vector containing all snake segment positions.
 */
std::vector<Snake::Position> Snake::GetPositions() const {
  return body_;
}