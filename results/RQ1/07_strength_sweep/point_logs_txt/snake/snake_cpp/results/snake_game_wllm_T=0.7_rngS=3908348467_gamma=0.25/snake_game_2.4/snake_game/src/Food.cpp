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

#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food() : position_(0, 0), consumed_(true), rng_(std::random_device{}()) {}

void Food::Generate(const Snake& snake) {
  // Create a set of all positions occupied by the snake for quick lookup
  std::set<Point> snake_positions;
  for (const auto& segment : snake.GetSegments()) {
    snake_positions.insert(segment);
  }

  // Generate a random position until we find one not occupied by the snake
  std::uniform_int_distribution<int> x_dist(-100, 100);
  std::uniform_int_distribution<int> y_dist(-100, 100);
  
  Point new_position;
  bool valid_position = false;
  
  // Try up to 100 times to find a valid position
  for (int i = 0; i < 100 && !valid_position; ++i) {
    new_position = Point(x_dist(rng_), y_dist(rng_));
    if (snake_positions.find(new_position) == snake_positions.end()) {
      valid_position = true;
    }
  }
  
  // If we couldn't find a valid position, use a fallback
  if (!valid_position) {
    new_position = Point(0, 0);
  }
  
  position_ = new_position;
  consumed_ = false;
}

Point Food::Consume() {
  if (consumed_) {
    throw std::runtime_error("Food already consumed");
  }
  
  consumed_ = true;
  return position_;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}