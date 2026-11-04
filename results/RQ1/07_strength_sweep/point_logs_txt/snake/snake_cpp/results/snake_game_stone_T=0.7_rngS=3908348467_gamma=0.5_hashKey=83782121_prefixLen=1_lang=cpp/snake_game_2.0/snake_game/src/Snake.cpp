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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : current_direction_(Direction::RIGHT) {
  // Initialize snake body with default starting position and length
  for (int i = 0; i < kDefaultInitialLength; ++i) {
    body_.push_back({kDefaultInitialX - i, kDefaultInitialY});
  }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one cell forward
 * in the current direction, and shifts the rest of the body accordingly.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (current_direction_) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
      head.first += 1;
      break;
  }
  
  // Shift body segments
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }
  
  // Set new head position
  body_[0] = head;
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Increases the snake's length by one segment, typically called when
 * the snake consumes food.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the tail position
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the current positions of all segments of the snake's body.
 * 
 * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment.
 */
std::vector<std::pair<int, int>> Snake::get_body_positions() const {
  return body_;
}