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

namespace snake_game {

Snake::Snake() : direction_{0, 1} {  // Default direction: up
  // Initialize snake with one segment at position (10, 10)
  body_.push_back({10, 10});
}

void Snake::move(const Position& direction) {
  // Store current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = {head.first + direction.first, head.second + direction.second};
  
  // Insert new head at front of body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless snake is growing)
  // In a full implementation, this would be handled by the Game class
  // For now, we'll remove the last element to simulate movement
  if (!body_.empty()) {
    body_.pop_back();
  }
  
  // Update direction
  direction_ = direction;
}

void Snake::grow() {
  // Get current tail position
  Position tail = body_.back();
  
  // Add new segment at tail position
  body_.push_back(tail);
}

Snake::Position Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};  // Return default position if snake is empty
  }
  return body_.front();
}

size_t Snake::get_length() const {
  return body_.size();
}

void Snake::set_position(const Position& position) {
  // Clear existing body
  body_.clear();
  
  // Add new head at specified position
  body_.push_back(position);
}

}  // namespace snake_game