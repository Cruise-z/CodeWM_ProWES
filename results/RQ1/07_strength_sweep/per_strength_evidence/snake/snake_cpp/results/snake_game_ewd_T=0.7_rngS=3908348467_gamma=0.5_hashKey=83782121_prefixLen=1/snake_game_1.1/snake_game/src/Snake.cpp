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
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake()
    : body_({{5, 5}, {4, 5}, {3, 5}}),  // Default snake with 3 segments
      direction_(Direction::kRight) {}   // Default direction right

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body position based on its current direction.
 * The head moves forward while the tail follows.
 */
void Snake::Move() {
  if (body_.empty()) {
    return;
  }

  // Get the current head position
  auto head = body_.front();

  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::kUp:
      head.first -= 1;
      break;
    case Direction::kDown:
      head.first += 1;
      break;
    case Direction::kLeft:
      head.second -= 1;
      break;
    case Direction::kRight:
      head.second += 1;
      break;
  }

  // Insert new head position at the beginning
  body_.insert(body_.begin(), head);
  
  // Remove the tail segment to maintain snake length
  body_.pop_back();
}

/**
 * @brief Makes the snake grow by adding a new segment.
 * 
 * Increases the snake's length by one segment, typically called
 * when the snake consumes food.
 */
void Snake::Grow() {
  if (body_.empty()) {
    return;
  }

  // Get the position of the last segment (tail)
  auto tail = body_.back();
  
  // Add new segment at the tail position (effectively extending the snake)
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The current head position of the snake
 */
Snake::Position Snake::GetHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();
}

/**
 * @brief Gets the full body of the snake.
 * 
 * @return Body The current body positions of the snake
 */
Snake::Body Snake::GetBody() const {
  return body_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return true if the snake has collided with itself, false otherwise
 */
bool Snake::HasCollidedWithSelf() const {
  if (body_.size() < 2) {
    return false;
  }
  
  // Get the head position
  auto head = body_.front();
  
  // Check if head position matches any body segment (excluding the head itself)
  return std::any_of(body_.begin() + 1, body_.end(),
                     [&head](const Position& pos) { return pos == head; });
}

/**
 * @brief Updates the snake's body based on movement.
 * 
 * Adds a new head position and removes the tail segment to simulate
 * movement. This is an internal helper method.
 */
void Snake::UpdateBody() {
  // Implementation is integrated into Move() method
  // This method exists for consistency with class interface
  // but actual body update happens in Move()
}