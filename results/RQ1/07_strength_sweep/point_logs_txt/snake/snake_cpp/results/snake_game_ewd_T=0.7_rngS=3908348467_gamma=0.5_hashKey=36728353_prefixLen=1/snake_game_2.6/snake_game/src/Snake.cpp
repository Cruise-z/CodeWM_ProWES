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
 */
Snake::Snake() : direction_(1, 0) {  // Default direction: right
  // Initialize with a simple body consisting of one segment at position (10, 10)
  body_.push_back({10, 10});
}

/**
 * @brief Moves the snake in the current direction.
 * 
 * Updates the snake's position by one step in its current direction.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = {head.first + direction_.first, head.second + direction_.second};
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last segment) to maintain length
  body_.pop_back();
}

/**
 * @brief Increases the length of the snake.
 * 
 * Called when the snake consumes food to grow its body.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the current tail position
  Position tail = body_.back();
  
  // Add a new segment at the tail position (effectively extending the snake)
  body_.push_back(tail);
}

/**
 * @brief Sets the current direction of the snake.
 * 
 * @param dx Change in x coordinate for the next move
 * @param dy Change in y coordinate for the next move
 */
void Snake::setDirection(int dx, int dy) {
  // Prevent 180-degree turns (can't reverse direction directly)
  if ((dx != 0 && direction_.first == 0) || (dy != 0 && direction_.second == 0)) {
    direction_.first = dx;
    direction_.second = dy;
  }
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The head position as a pair of integers
 */
Snake::Position Snake::getPosition() const {
  if (body_.empty()) {
    throw std::out_of_range("Snake has no body segments");
  }
  return body_.front();
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param pos New head position
 */
void Snake::setPosition(const Position& pos) {
  if (body_.empty()) {
    body_.push_back(pos);
  } else {
    body_.front() = pos;
  }
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake
 */
size_t Snake::getLength() const {
  return body_.size();
}

/**
 * @brief Gets all positions of the snake's body.
 * 
 * @return Vector containing all body segment positions
 */
Snake::Positions Snake::getPositions() const {
  return body_;
}