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
 * @brief Constructs a new Snake instance with default starting position.
 * 
 * Initializes the snake with a single segment at the center of the map.
 */
Snake::Snake() : body_{{10, 10}}, direction_(1) {}  // Start facing right

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing
 * the tail segment, unless the snake is growing.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head;
  switch (direction_) {
    case 0:  // Up
      new_head = {head.first, head.second - 1};
      break;
    case 1:  // Right
      new_head = {head.first + 1, head.second};
      break;
    case 2:  // Down
      new_head = {head.first, head.second + 1};
      break;
    case 3:  // Left
      new_head = {head.first - 1, head.second};
      break;
    default:
      new_head = head;  // Keep current position if invalid direction
  }
  
  // Add new head
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (unless growing)
  body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. The new segment is added at the
 * position where the snake's head currently is.
 */
void Snake::Grow() {
  // Add a new segment at the current head position
  if (!body_.empty()) {
    body_.push_back(body_.back());
  }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head segment
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body
 */
size_t Snake::GetLength() const {
  return body_.size();
}

/**
 * @brief Sets the snake's current position.
 * 
 * @param position The new position for the snake's head
 */
void Snake::SetPosition(const Position& position) {
  if (!body_.empty()) {
    body_.front() = position;
  }
}