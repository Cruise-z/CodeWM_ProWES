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

// Static constant definitions
const Snake::Position Snake::kDefaultStartPosition = {10, 10};
const size_t Snake::kDefaultLength = 3;
const std::pair<int, int> Snake::kDefaultDirection = {1, 0};

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : body_(kDefaultLength, kDefaultStartPosition),
      direction_(kDefaultDirection) {
  // Initialize the snake body with default positions
  for (size_t i = 0; i < kDefaultLength; ++i) {
    body_[i] = {kDefaultStartPosition.first - static_cast<int>(i), kDefaultStartPosition.second};
  }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body by adding a new head position and removing the tail,
 * effectively moving the snake forward.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Calculate new head position based on current direction
  Position new_head = body_.front();
  new_head.first += direction_.first;
  new_head.second += direction_.second;

  // Add new head to front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (last element)
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * Called when the snake consumes food. Increases the snake's length by one segment.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Add new segment at the tail position
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();
}

/**
 * @brief Gets the complete body of the snake.
 * 
 * @return Body The vector of positions representing the snake's body segments
 */
Snake::Body Snake::GetBody() const {
  return body_;
}

/**
 * @brief Sets the direction the snake should move next.
 * 
 * @param dx Change in x coordinate for next move
 * @param dy Change in y coordinate for next move
 */
void Snake::SetDirection(int dx, int dy) {
  // Prevent 180-degree turns (can't reverse direction directly)
  if ((dx != 0 && direction_.first == 0) || (dy != 0 && direction_.second == 0)) {
    direction_ = {dx, dy};
  }
}