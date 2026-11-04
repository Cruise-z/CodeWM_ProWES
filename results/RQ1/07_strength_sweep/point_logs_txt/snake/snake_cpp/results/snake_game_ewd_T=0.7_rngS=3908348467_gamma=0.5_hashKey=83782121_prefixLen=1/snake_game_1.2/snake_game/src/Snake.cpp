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
 * The snake starts with a body consisting of one segment at position (10, 10)
 * and moves to the right by default.
 */
Snake::Snake()
    : body_{{10, 10}},
      direction_(Direction::kRight) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body by adding a new head position and removing the tail.
 * The direction of movement is determined by the internal direction state.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.second -= 1;
      break;
    case Direction::kDown:
      head.second += 1;
      break;
    case Direction::kLeft:
      head.first -= 1;
      break;
    case Direction::kRight:
      head.first += 1;
      break;
  }
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail segment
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
  
  // Get the tail position
  Position tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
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
 * @brief Gets the entire body of the snake.
 * 
 * @return Body A vector containing all positions of the snake segments
 */
Snake::Body Snake::GetBody() const {
  return body_;
}