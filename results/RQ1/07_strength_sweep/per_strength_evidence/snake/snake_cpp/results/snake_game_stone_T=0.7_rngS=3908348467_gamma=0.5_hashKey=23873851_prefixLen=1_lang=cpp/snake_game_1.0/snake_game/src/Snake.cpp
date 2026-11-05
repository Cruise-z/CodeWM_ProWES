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
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and size.
 */
Snake::Snake()
    : segments_({{10, 10}}),  // Start at center of 20x20 map
      direction_(1),           // Start moving right
      should_grow_(false) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing
 * the tail segment, unless the snake is growing.
 */
void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Get current head position
  auto head = segments_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 1:  // Right
      head.first += 1;
      break;
    case -1: // Left
      head.first -= 1;
      break;
    case 2:  // Down
      head.second += 1;
      break;
    case -2: // Up
      head.second -= 1;
      break;
    default:
      throw std::invalid_argument("Invalid snake direction");
  }
  
  // Add new head
  segments_.insert(segments_.begin(), head);
  
  // Remove tail if not growing
  if (!should_grow_) {
    segments_.pop_back();
  } else {
    // Reset grow flag
    should_grow_ = false;
  }
}

/**
 * @brief Increases the snake's size by adding a new segment.
 * 
 * This method should be called when the snake consumes food.
 */
void Snake::Grow() {
  should_grow_ = true;
}

/**
 * @brief Gets the current size of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::GetSize() const {
  return segments_.size();
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the head.
 */
std::pair<int, int> Snake::GetHeadPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

/**
 * @brief Gets all segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector containing all segment positions.
 */
std::vector<std::pair<int, int>> Snake::GetSegments() const {
  return segments_;
}