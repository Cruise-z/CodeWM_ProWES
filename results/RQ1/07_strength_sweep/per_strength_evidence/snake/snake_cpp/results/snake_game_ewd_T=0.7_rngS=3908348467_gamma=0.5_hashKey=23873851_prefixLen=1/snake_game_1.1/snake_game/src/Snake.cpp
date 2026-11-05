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
Snake::Snake() : direction_(Direction::kRight) {
  // Initialize with a simple body consisting of three segments
  body_.push_back({1, 1});  // Head
  body_.push_back({0, 1});  // Middle segment
  body_.push_back({0, 0});  // Tail
}

/**
 * @brief Moves the snake one step in the current direction.
 * 
 * Updates the snake's position by moving its head one grid cell forward
 * in the current direction, and shifts the rest of the body accordingly.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  Position new_head = body_[0];
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      new_head.first -= 1;
      break;
    case Direction::kDown:
      new_head.first += 1;
      break;
    case Direction::kLeft:
      new_head.second -= 1;
      break;
    case Direction::kRight:
      new_head.second += 1;
      break;
  }

  // Shift all body segments one position forward
  for (size_t i = body_.size() - 1; i > 0; --i) {
    body_[i] = body_[i - 1];
  }
  
  // Place the new head at the front
  body_[0] = new_head;
}

/**
 * @brief Increases the length of the snake by one segment.
 * 
 * This method should be called when the snake consumes food.
 * The new segment is added to the tail of the snake.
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
 * @return Position The coordinates of the snake's head.
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_[0];
}

/**
 * @brief Gets all positions occupied by the snake's body.
 * 
 * @return std::vector<Position> A vector containing all body segment positions.
 */
std::vector<Snake::Position> Snake::GetBodyPositions() const {
  return body_;
}