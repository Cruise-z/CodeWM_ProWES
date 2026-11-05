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
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(1) {  // Start moving right
  // Initialize with a single segment at the center of the map
  body_.push_back({10, 10});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail segment is removed, and a new head segment is added
 * in the direction of movement.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 0:  // Up
      head[1] -= 1;
      break;
    case 1:  // Right
      head[0] += 1;
      break;
    case 2:  // Down
      head[1] += 1;
      break;
    case 3:  // Left
      head[0] -= 1;
      break;
    default:
      throw std::invalid_argument("Invalid snake direction");
  }
  
  // Add new head
  body_.insert(body_.begin(), head);
  
  // Remove tail
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its head.
 * 
 * This method should be called when the snake consumes food.
 * The snake's length increases by one segment.
 */
void Snake::Grow() {
  // If snake has no body, add a segment at the head position
  if (body_.empty()) {
    body_.push_back({10, 10});
    return;
  }
  
  // Copy the last segment to extend the snake
  auto tail = body_.back();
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
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::vector<int> The x,y coordinates of the snake's head.
 */
std::vector<int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {};
  }
  return body_.front();
}