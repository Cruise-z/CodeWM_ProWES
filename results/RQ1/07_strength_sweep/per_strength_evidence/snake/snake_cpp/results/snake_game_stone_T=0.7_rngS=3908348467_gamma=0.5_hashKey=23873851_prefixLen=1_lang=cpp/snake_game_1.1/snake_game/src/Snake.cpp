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
 * Initializes the snake at the starting position (0, 0) facing right.
 */
Snake::Snake()
    : position_(0, 0),
      direction_(Direction::RIGHT) {
  // Initialize body with one segment at the head position
  body_.clear();
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows behind its head.
 */
void Snake::Move() {
  // Store current head position
  auto old_head = position_;
  
  // Calculate new head position based on direction
  switch (direction_) {
    case Direction::UP:
      position_.second -= 1;
      break;
    case Direction::DOWN:
      position_.second += 1;
      break;
    case Direction::LEFT:
      position_.first -= 1;
      break;
    case Direction::RIGHT:
      position_.first += 1;
      break;
  }
  
  // Update body: shift all segments one position forward
  // The old head becomes the new body segment
  if (!body_.empty()) {
    body_.pop_back();  // Remove tail
  }
  body_.insert(body_.begin(), old_head);  // Insert old head at beginning
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is called when the snake consumes food, extending its length.
 */
void Snake::Grow() {
  // Add new segment at the tail (current last body segment)
  if (!body_.empty()) {
    body_.push_back(body_.back());
  } else {
    // If no body segments, add segment at head position
    body_.push_back(position_);
  }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return std::pair<int, int> The x and y coordinates of the snake's head.
 */
std::pair<int, int> Snake::GetPosition() const {
  return position_;
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction The new direction for the snake.
 */
void Snake::SetDirection(Direction direction) {
  // Prevent 180-degree turns (can't go directly opposite)
  if ((direction_ == Direction::UP && direction != Direction::DOWN) ||
      (direction_ == Direction::DOWN && direction != Direction::UP) ||
      (direction_ == Direction::LEFT && direction != Direction::RIGHT) ||
      (direction_ == Direction::RIGHT && direction != Direction::LEFT)) {
    direction_ = direction;
  }
}

/**
 * @brief Gets the body segments of the snake.
 * 
 * @return std::vector<std::pair<int, int>> The body segments of the snake.
 */
std::vector<std::pair<int, int>> Snake::GetBody() const {
  return body_;
}