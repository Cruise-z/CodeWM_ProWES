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
Snake::Snake()
    : body_({{10, 10}, {9, 10}, {8, 10}}),  // Initial snake with 3 segments
      direction_(Direction::RIGHT) {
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

  // Get the current head position
  auto head = body_.front();
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      head.second -= 1;
      break;
    case Direction::DOWN:
      head.second += 1;
      break;
    case Direction::LEFT:
      head.first -= 1;
      break;
    case Direction::RIGHT:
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
 * This method should be called when the snake consumes food to increase its length.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the tail position
  auto tail = body_.back();
  
  // Add new segment at the tail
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
 * @return Body The vector of positions representing the snake's body
 */
Snake::Body Snake::GetBody() const {
  return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if the snake's head has intersected with any part of its body
 * @return false otherwise
 */
bool Snake::IsSelfCollision() const {
  if (body_.size() < 2) {
    return false;
  }
  
  const auto head = body_.front();
  
  // Check if head collides with any body segment (excluding the head itself)
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Position& pos) { return pos == head; });
}