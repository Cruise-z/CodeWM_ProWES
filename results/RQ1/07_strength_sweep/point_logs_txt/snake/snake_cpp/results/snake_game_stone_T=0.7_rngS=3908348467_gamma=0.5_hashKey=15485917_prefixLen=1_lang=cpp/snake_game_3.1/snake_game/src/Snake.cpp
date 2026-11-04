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
 * Initializes the snake with a starting position.
 * 
 * @param start_position The initial position of the snake's head.
 */
Snake::Snake(std::pair<int, int> start_position)
    : direction_(1, 0) {  // Default direction: right
  body_.push_back(start_position);
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's body positions based on its current direction.
 * The head moves forward, and the tail follows.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  head.first += direction_.first;
  head.second += direction_.second;
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove the tail (last element)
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
  auto tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::GetLength() const {
  return body_.size();
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A pair representing the x and y coordinates of the head.
 */
std::pair<int, int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return std::make_pair(0, 0);
  }
  return body_.front();
}

/**
 * @brief Gets all positions of the snake's body segments.
 * 
 * @return A vector of pairs representing the x and y coordinates of each segment.
 */
std::vector<std::pair<int, int>> Snake::GetBodyPositions() const {
  return body_;
}