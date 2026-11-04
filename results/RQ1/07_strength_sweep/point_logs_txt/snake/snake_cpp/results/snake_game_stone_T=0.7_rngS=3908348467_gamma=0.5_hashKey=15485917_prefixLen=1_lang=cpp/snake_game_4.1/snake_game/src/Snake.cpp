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
Snake::Snake() : direction_{0, 1} {
  // Initialize snake body with default starting position
  body_.reserve(kInitialLength);
  body_.push_back({10, 10});  // Head position
  body_.push_back({10, 9});   // Segment 1
  body_.push_back({10, 8});   // Segment 2
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's head position based on its current direction.
 * The rest of the body follows the head in the next frame.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save current head position
  Position old_head = body_.front();
  
  // Calculate new head position
  Position new_head = {old_head.first + direction_.first, 
                       old_head.second + direction_.second};
  
  // Shift all body segments forward (remove tail, insert new head)
  body_.pop_back();
  body_.insert(body_.begin(), new_head);
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 * It increases the snake's total length by one segment.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail (last element)
  Position tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Sets the current direction of the snake.
 * 
 * @param direction The new direction for the snake (e.g., up, down, left, right).
 */
void Snake::SetDirection(const Position& direction) {
  // Prevent 180-degree turns (can't reverse into itself)
  if ((direction.first != 0 && direction.first != -direction_.first) ||
      (direction.second != 0 && direction.second != -direction_.second)) {
    direction_ = direction;
  }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The head position as a coordinate pair.
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if empty
  }
  return body_.front();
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
 * @brief Gets the positions of all segments of the snake.
 * 
 * @return A vector containing all positions of the snake's body segments.
 */
std::vector<Snake::Position> Snake::GetBody() const {
  return body_;
}