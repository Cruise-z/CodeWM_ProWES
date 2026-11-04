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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : segments_({{kDefaultX, kDefaultY}}),
      direction_({1, 0}) {}  // Start moving right

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 */
void Snake::move() {
  if (segments_.empty()) {
    return;
  }

  // Get the current head position
  auto head = segments_.front();
  
  // Calculate new head position based on direction
  head.first += direction_.first;
  head.second += direction_.second;
  
  // Insert new head position at the beginning
  segments_.insert(segments_.begin(), head);
  
  // Remove the tail (last segment)
  segments_.pop_back();
}

/**
 * @brief Increases the snake's length by one segment.
 * 
 * Called when the snake consumes food to grow longer.
 */
void Snake::grow() {
  if (segments_.empty()) {
    return;
  }
  
  // Get the position of the tail (last segment)
  auto tail = segments_.back();
  
  // Add a new segment at the tail position
  segments_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake
 */
size_t Snake::get_length() const {
  return segments_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x,y coordinates of the snake's head
 */
std::pair<int, int> Snake::get_head_position() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}