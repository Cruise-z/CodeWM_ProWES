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
Snake::Snake() : direction_(0, 1) {  // Default direction: up
  // Initialize with a single segment at the center of the map
  body_.push_back({10, 10});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body positions based on its current direction.
 * The head moves forward while the tail follows.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  head.first += direction_.first;
  head.second += direction_.second;
  
  // Insert new head at the beginning
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last segment)
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * Increases the snake's length by one segment, typically called
 * when the snake consumes food.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake.
 */
size_t Snake::get_length() const {
  return body_.size();
}

/**
 * @brief Gets the position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the head.
 */
std::pair<int, int> Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::set_direction(const std::pair<int, int>& direction) {
  // Avoid 180-degree turns (can't reverse direction)
  if ((direction.first != 0 && direction.first == -direction_.first) ||
      (direction.second != 0 && direction.second == -direction_.second)) {
    return;
  }
  
  direction_ = direction;
}