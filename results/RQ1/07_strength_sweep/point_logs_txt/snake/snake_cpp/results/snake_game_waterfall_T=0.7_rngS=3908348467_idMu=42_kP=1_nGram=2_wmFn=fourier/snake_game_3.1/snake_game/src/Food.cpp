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
#include <functional>

Food::Food() : positioned_(false) {
  // Initialize random number generator with a seed
  rng_.seed(std::random_device{}());
}

void Food::Generate(const Map& map) {
  if (positioned_) {
    // If food is already positioned, do nothing
    return;
  }
  
  // Create a predicate to check if a point is valid (not occupied by snake)
  auto is_valid_position = [&map, this](const Point& point) -> bool {
    return map.IsWithinBounds(point) && !map.IsCollisionWithSnake(point, snake_);
  };
  
  // Try to find a valid position
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  Point candidate;
  bool found = false;
  
  // Limit attempts to avoid infinite loops
  const int max_attempts = 1000;
  for (int i = 0; i < max_attempts && !found; ++i) {
    candidate = Point(x_dist(rng_), y_dist(rng_));
    if (is_valid_position(candidate)) {
      found = true;
    }
  }
  
  // Set position if found, otherwise leave unpositioned
  if (found) {
    position_ = candidate;
    positioned_ = true;
  } else {
    // In case of failure, keep current state (unpositioned)
    // This could be improved with more sophisticated fallback logic
  }
}

void Food::Consume() {
  // Reset positioned flag to indicate food has been consumed
  positioned_ = false;
}

Point Food::GetPosition() const {
  return positioned_ ? position_ : Point(-1, -1);  // Return invalid point if not positioned
}

bool Food::IsPositioned() const {
  return positioned_;
}