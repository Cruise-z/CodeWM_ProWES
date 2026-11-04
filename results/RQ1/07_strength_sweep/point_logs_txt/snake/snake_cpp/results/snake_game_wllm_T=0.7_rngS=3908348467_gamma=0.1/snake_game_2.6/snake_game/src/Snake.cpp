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

Snake::Snake() : direction_(1, 0) {  // Start moving right by default
  // Initialize with a single segment at the center of a typical 20x20 map
  body_.push_back({10, 10});
}

void Snake::move() {
  if (body_.empty()) {
    return;
  }
  
  // Calculate new head position based on current direction
  auto head = body_.front();
  head.first += direction_.first;
  head.second += direction_.second;
  
  // Add new head position
  body_.insert(body_.begin(), head);
  
  // Remove tail segment (unless we're about to grow)
  body_.pop_back();
}

void Snake::grow() {
  if (body_.empty()) {
    return;
  }
  
  // Add a new segment at the tail position
  body_.push_back(body_.back());
}

std::pair<int, int> Snake::get_head_position() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

std::vector<std::pair<int, int>> Snake::get_body_positions() const {
  return body_;
}