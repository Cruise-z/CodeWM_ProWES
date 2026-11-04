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
Snake::Snake() : direction_(0, 1) {  // Start moving right
  // Initialize snake body with default length
  for (int i = 0; i < kDefaultLength; ++i) {
    body_.push_back({kDefaultX - i, kDefaultY});
  }
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's body positions to reflect movement. The head moves
 * according to the current direction, and the tail follows.
 */
void Snake::move() {
  if (body_.empty()) {
    return;
  }

  // Save the current head position
  auto new_head = body_.front();
  
  // Calculate new head position based on direction
  new_head.first += direction_.first;
  new_head.second += direction_.second;
  
  // Insert new head at the beginning
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last element)
  body_.pop_back();
}

/**
 * @brief Grows the snake by adding a new segment to its body.
 * 
 * Called when the snake consumes food. Adds a new segment at the tail
 * of the snake, effectively increasing its length.
 */
void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Get the position of the tail
  auto tail = body_.back();
  
  // Add new segment at the tail position
  body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return Position The coordinates of the snake's head
 */
Snake::Position Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

/**
 * @brief Gets the current body segments of the snake.
 * 
 * @return Body A vector containing all body segment positions
 */
Snake::Body Snake::get_body() const {
  return body_;
}