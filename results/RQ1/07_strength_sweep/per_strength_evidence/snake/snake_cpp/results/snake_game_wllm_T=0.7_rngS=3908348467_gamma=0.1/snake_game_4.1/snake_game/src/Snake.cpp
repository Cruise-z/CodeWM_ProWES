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

Snake::Snake(const Position& initial_position) {
  body_.push_back(initial_position);
}

void Snake::Move(const Position& direction) {
  if (body_.empty()) {
    return;
  }
  
  // Calculate new head position
  Position new_head = {
    body_.front().first + direction.first,
    body_.front().second + direction.second
  };
  
  // Insert new head at the beginning
  body_.insert(body_.begin(), new_head);
  
  // Remove tail (last element)
  body_.pop_back();
}

void Snake::Grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

size_t Snake::GetLength() const {
  return body_.size();
}

Position Snake::GetHead() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

std::vector<Position> Snake::GetPositions() const {
  return body_;
}