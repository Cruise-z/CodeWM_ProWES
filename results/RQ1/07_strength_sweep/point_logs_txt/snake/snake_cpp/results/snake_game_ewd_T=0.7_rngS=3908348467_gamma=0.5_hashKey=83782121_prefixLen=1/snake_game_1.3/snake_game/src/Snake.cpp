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
 * @brief Constructs a new Snake instance with default starting position.
 * 
 * Initializes the snake with a default starting position at (0, 0).
 */
Snake::Snake() : direction_(1, 0) {
  // Initialize with a single segment at origin
  body_.push_back({0, 0});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by moving its head one unit forward
 * in the current direction while maintaining the body segments.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Calculate new head position based on current direction
  Position new_head = body_.front();
  new_head.first += direction_.first;
  new_head.second += direction_.second;

  // Insert new head at the beginning
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail segment (unless we're growing)
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * Increases the snake's length by appending a new segment to the tail
 * when food is consumed.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Add a new segment at the tail position
  Position tail = body_.back();
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The current head position of the snake
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the complete body of the snake.
 * 
 * @return Body The vector containing all positions of the snake's body segments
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
  // Prevent 180-degree turns (can't reverse direction directly)
  if ((dx == 0 && dy == 0) || 
      (direction_.first == -dx && direction_.second == -dy)) {
    return;
  }
  
  direction_.first = dx;
  direction_.second = dy;
}