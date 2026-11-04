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

Snake::Snake() : direction_("right") {
  // Initialize snake with a single segment at position (0, 0)
  body_.push_back({0, 0});
}

void Snake::move(const std::string& direction) {
  if (body_.empty()) {
    return;
  }

  // Store the current head position
  Position head = body_.front();
  
  // Calculate new head position based on direction
  Position new_head = head;
  if (direction == "up") {
    new_head.first -= 1;
  } else if (direction == "down") {
    new_head.first += 1;
  } else if (direction == "left") {
    new_head.second -= 1;
  } else if (direction == "right") {
    new_head.second += 1;
  } else {
    // Invalid direction, do nothing
    return;
  }
  
  // Update direction
  direction_ = direction;
  
  // Add new head position
  body_.insert(body_.begin(), new_head);
  
  // Remove tail segment (unless we're about to grow)
  // This is handled by the grow() method when food is consumed
}

void Snake::grow() {
  // Simply don't remove the tail when growing
  // The next move will naturally add a new head and remove the old tail
  // unless we want to keep the tail, in which case we don't remove anything
  // For simplicity, we'll just leave the tail as is, which means the snake grows
  // by keeping the new head and not removing the tail until next move
}

Position Snake::getHeadPosition() const {
  if (body_.empty()) {
    return {0, 0};
  }
  return body_.front();
}

std::vector<Position> Snake::getPositions() const {
  return body_;
}

void Snake::setPosition(const Position& position) {
  body_.clear();
  body_.push_back(position);
}