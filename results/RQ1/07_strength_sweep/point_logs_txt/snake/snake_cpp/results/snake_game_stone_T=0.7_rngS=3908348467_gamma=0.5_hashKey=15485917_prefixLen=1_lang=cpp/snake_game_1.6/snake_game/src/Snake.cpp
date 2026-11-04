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

Snake::Snake(const Point& initial_position)
    : body_({initial_position}), direction_(0, 1) {
  // Initialize snake with one segment at the specified position
  // Default direction is upward (y decreases)
}

void Snake::Move() {
  if (body_.empty()) {
    return;  // Nothing to move
  }

  // Calculate new head position based on current direction
  Point new_head(body_.front().x + direction_.first, 
                 body_.front().y + direction_.second);

  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);

  // Remove tail (last element) to simulate movement
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the tail (last element)
  if (body_.empty()) {
    return;  // Nothing to grow
  }
  
  Point tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

size_t Snake::GetLength() const {
  return body_.size();
}

Point Snake::GetHead() const {
  if (body_.empty()) {
    return Point(0, 0);  // Return default point if empty
  }
  return body_.front();
}

std::vector<Point> Snake::GetBody() const {
  return body_;
}

void Snake::SetDirection(int dx, int dy) {
  // Prevent 180-degree turns (can't reverse direction)
  if ((dx != 0 || dy != 0) && 
      !(dx == -direction_.first && dy == -direction_.second)) {
    direction_.first = dx;
    direction_.second = dy;
  }
}