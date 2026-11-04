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
#include "Map.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * @param initial_position The starting position of the snake's head.
 */
Snake::Snake(std::pair<int, int> initial_position)
    : segments_({initial_position}),
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's body positions based on the given direction.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
  // Update the current direction
  current_direction_ = direction;
  
  // Get the current head position
  auto head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction) {
    case Direction::UP:
      head.first -= 1;
      break;
    case Direction::DOWN:
      head.first += 1;
      break;
    case Direction::LEFT:
      head.second -= 1;
      break;
    case Direction::RIGHT:
      head.second += 1;
      break;
  }
  
  // Insert new head position at the beginning
  segments_.insert(segments_.begin(), head);
  
  // Remove the tail (last segment) to maintain snake length
  segments_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food.
 */
void Snake::Grow() {
  // Get the current tail position
  auto tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

/**
 * @brief Gets the current head position of the snake.
 * 
 * @return The coordinates of the snake's head.
 */
std::pair<int, int> Snake::GetHead() const {
  return segments_.front();
}

/**
 * @brief Gets the current size of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::GetSize() const {
  return segments_.size();
}

/**
 * @brief Gets the positions of all snake segments.
 * 
 * @return A vector containing the positions of all snake segments.
 */
const std::vector<std::pair<int, int>>& Snake::GetSegments() const {
  return segments_;
}