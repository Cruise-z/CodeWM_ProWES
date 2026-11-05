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

// Static constant definitions
const std::vector<int> Snake::kDefaultStartPos_ = {10, 10};
const size_t Snake::kDefaultLength_ = 3;

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : direction_(4) {  // Start moving right
  // Initialize snake body with default position and length
  for (size_t i = 0; i < kDefaultLength_; ++i) {
    body_.push_back({kDefaultStartPos_[0] - static_cast<int>(i), kDefaultStartPos_[1]});
  }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The tail segment is removed, and a new head segment is added
 * in the direction of movement.
 */
void Snake::Move() {
  if (body_.empty()) return;
  
  // Get current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case 1:  // UP
      head[1] -= 1;
      break;
    case 2:  // DOWN
      head[1] += 1;
      break;
    case 3:  // LEFT
      head[0] -= 1;
      break;
    case 4:  // RIGHT
      head[0] += 1;
      break;
  }
  
  // Add new head
  body_.insert(body_.begin(), head);
  
  // Remove tail
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * This method is typically called when the snake consumes food.
 * The new segment is added to the end of the snake's body.
 */
void Snake::Grow() {
  if (body_.empty()) return;
  
  // Get the last segment (tail)
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::vector<int> The x,y coordinates of the snake's head.
 */
std::vector<int> Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return size_t The number of segments in the snake's body.
 */
size_t Snake::GetLength() const {
  return body_.size();
}

/**
 * @brief Sets the direction the snake will move in the next step.
 * 
 * @param direction The new direction for the snake (e.g., UP, DOWN, LEFT, RIGHT).
 */
void Snake::SetDirection(int direction) {
  // Prevent 180-degree turns
  if ((direction == 1 && direction_ != 2) ||
      (direction == 2 && direction_ != 1) ||
      (direction == 3 && direction_ != 4) ||
      (direction == 4 && direction_ != 3)) {
    direction_ = direction;
  }
}