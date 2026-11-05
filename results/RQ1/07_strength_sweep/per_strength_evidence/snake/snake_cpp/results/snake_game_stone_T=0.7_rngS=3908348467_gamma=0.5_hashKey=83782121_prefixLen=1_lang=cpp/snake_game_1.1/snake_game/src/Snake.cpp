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

// Define static constants
const Snake::Position Snake::kDefaultStartPosition = {10, 10};
const size_t Snake::kDefaultLength = 3;

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : body_(kDefaultLength, kDefaultStartPosition),
      direction_(0, 1) {
  // Initialize the snake body with default positions
  for (size_t i = 0; i < kDefaultLength; ++i) {
    body_[i].first = kDefaultStartPosition.first;
    body_[i].second = kDefaultStartPosition.second - static_cast<int>(i);
  }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body positions by moving the head forward and
 * shifting all other segments accordingly.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position new_head = body_.front();

  // Calculate new head position based on direction
  new_head.first += direction_.first;
  new_head.second += direction_.second;

  // Shift all body segments
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }

  // Set new head position
  body_[0] = new_head;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its body
 * by one segment.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Add a new segment at the tail
  body_.push_back(body_.back());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return Body The vector of position coordinates representing the snake's body
 */
Snake::Body Snake::GetBody() const {
  return body_;
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param dx Change in x-coordinate for the next move
 * @param dy Change in y-coordinate for the next move
 */
void Snake::SetDirection(int dx, int dy) {
  // Prevent 180-degree turns
  if ((dx != 0 && direction_.first == 0) || (dy != 0 && direction_.second == 0)) {
    direction_.first = dx;
    direction_.second = dy;
  }
}