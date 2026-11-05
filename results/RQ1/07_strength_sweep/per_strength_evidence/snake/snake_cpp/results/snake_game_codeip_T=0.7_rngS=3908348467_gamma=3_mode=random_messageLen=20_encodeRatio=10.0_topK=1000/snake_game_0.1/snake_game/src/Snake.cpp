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

Snake::Snake() : direction_{0, 1} {
  // Initialize snake with a single segment at the center of the map
  // Default starting position (10, 10) for a 20x20 map
  body_.push_back({10, 10});
}

void Snake::move(const Point& direction) {
  // Store the current head position
  Point head = body_.front();
  
  // Calculate new head position based on direction
  Point new_head = {head.first + direction.first, head.second + direction.second};
  
  // Insert new head at the beginning of the body
  body_.insert(body_.begin(), new_head);
  
  // Remove the tail (last segment) to simulate movement
  body_.pop_back();
  
  // Update direction
  direction_ = direction;
}

void Snake::grow() {
  // Get the current tail position
  Point tail = body_.back();
  
  // Add a new segment at the tail position
  body_.push_back(tail);
}

Point Snake::getHeadPosition() const {
  return body_.front();
}

int Snake::getSize() const {
  return static_cast<int>(body_.size());
}

void Snake::setPosition(const Point& position) {
  // Clear existing body
  body_.clear();
  
  // Add new head position
  body_.push_back(position);
}