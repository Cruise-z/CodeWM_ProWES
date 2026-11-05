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

  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 0:  // Up
      head.second -= 1;
      break;
    case 1:  // Right
      head.first += 1;
      break;
    case 2:  // Down
      head.second += 1;
      break;
    case 3:  // Left
      head.first -= 1;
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
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * This method is called when the snake consumes food. It adds a new
 * segment to the end of the snake's body.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body.
 */
size_t Snake::GetLength() const {
  return body_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the head.
 */
std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return bool True if the snake has collided with itself, false otherwise.
 */
bool Snake::IsSelfCollided() const {
  if (body_.size() < 2) {
    return false;
  }
  
  const auto head = body_.front();
  // Check if head collides with any body segment (excluding the head itself)
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const std::pair<int, int>& segment) {
                       return segment == head;
                     });
}

/**
 * @brief Updates the snake's body based on movement.
 * 
 * Adds a new head segment and removes the tail segment.
 */
void Snake::UpdateBody() {
  // This method is internal and called by Move()
  // Implementation is included in Move() method
}