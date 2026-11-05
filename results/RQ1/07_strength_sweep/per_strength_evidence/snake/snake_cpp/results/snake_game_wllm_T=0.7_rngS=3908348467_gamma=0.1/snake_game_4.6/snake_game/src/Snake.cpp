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

Snake::Snake(const Position& initial_position) : body_{initial_position} {}

void Snake::Move(const Position& direction) {
  // Calculate new head position
  Position new_head = {body_[0].first + direction.first, 
                       body_[0].second + direction.second};
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (last element) to maintain snake length
  body_.pop_back();
}

void Snake::Grow() {
  // Get the position of the last segment (tail)
  Position tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

size_t Snake::GetLength() const {
  return body_.size();
}

Position Snake::GetHead() const {
  return body_.front();
}

std::vector<Position> Snake::GetPositions() const {
  return body_;
}