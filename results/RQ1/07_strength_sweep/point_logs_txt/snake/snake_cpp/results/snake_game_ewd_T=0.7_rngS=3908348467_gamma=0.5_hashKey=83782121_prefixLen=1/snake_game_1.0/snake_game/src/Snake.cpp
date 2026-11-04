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
 * @brief Constructs a new Snake instance with default initial position.
 * 
 * The snake starts with a default length and position in the center of the map.
 */
Snake::Snake() : direction_(1) {  // Start moving to the right
  // Initialize with three segments in the center of a 20x20 map
  segments_.push_back({10, 10});  // Head
  segments_.push_back({9, 10});   // Body
  segments_.push_back({8, 10});   // Tail
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head's movement.
 */
void Snake::Move() {
  if (segments_.empty()) {
    return;
  }

  // Save the current head position
  auto head = segments_.front();
  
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
  
  // Insert new head position
  segments_.insert(segments_.begin(), head);
  
  // Remove tail segment (unless we're growing)
  segments_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its length
 * by one segment.
 */
void Snake::Grow() {
  if (segments_.empty()) {
    return;
  }
  
  // Get the position of the last segment (tail)
  auto tail = segments_.back();
  
  // Add new segment at the tail position
  segments_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::GetPosition() const {
  if (segments_.empty()) {
    return {0, 0};
  }
  return segments_.front();
}

/**
 * @brief Gets the current positions of all segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment.
 */
std::vector<std::pair<int, int>> Snake::GetSegments() const {
  return segments_;
}