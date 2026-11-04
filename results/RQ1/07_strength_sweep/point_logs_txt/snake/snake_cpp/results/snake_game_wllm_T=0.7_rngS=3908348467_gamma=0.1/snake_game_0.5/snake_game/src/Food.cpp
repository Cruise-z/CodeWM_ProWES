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

Food::Food(int32_t map_width, int32_t map_height)
    : map_width_(map_width),
      map_height_(map_height),
      is_available_(false),
      rng_(std::random_device{}()),
      x_dist_(0, map_width - 1),
      y_dist_(0, map_height - 1) {
  // Initially no food is available
  position_ = Point(-1, -1);
}

void Food::Generate(const Snake& snake) {
  if (map_width_ <= 0 || map_height_ <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }

  // Create a set of all snake segments for quick lookup
  std::set<Point> snake_segments;
  for (const auto& segment : snake.GetSegments()) {
    snake_segments.insert(segment);
  }

  // Try to find a valid position for food
  int max_attempts = map_width_ * map_height_;  // Prevent infinite loop
  int attempts = 0;
  
  do {
    // Generate random position
    position_ = Point(x_dist_(rng_), y_dist_(rng_));
    attempts++;
    
    // If we've tried too many times, throw an exception
    if (attempts > max_attempts) {
      throw std::runtime_error("Unable to generate food position without overlapping snake");
    }
  } while (snake_segments.find(position_) != snake_segments.end());

  // Food is now available at the generated position
  is_available_ = true;
}

bool Food::Consume() {
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  return false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}