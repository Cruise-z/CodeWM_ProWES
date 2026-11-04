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
#include <chrono>

Food::Food() : positioned_(false) {
  // Seed the random number generator with current time
  auto now = std::chrono::high_resolution_clock::now();
  rng_.seed(now.time_since_epoch().count());
}

void Food::Generate(const Map& map) {
  if (positioned_) {
    // If food is already positioned, we don't regenerate it
    return;
  }

  // Generate a random position until we find one that doesn't collide with snake
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  Point new_position;
  bool valid_position = false;
  
  // Try up to 100 times to find a valid position
  for (int i = 0; i < 100 && !valid_position; ++i) {
    new_position = Point(x_dist(rng_), y_dist(rng_));
    
    // Check if the position is within bounds
    if (map.IsWithinBounds(new_position)) {
      // Check if the position doesn't collide with snake
      if (!map.IsCollisionWithSnake(new_position, Snake())) {
        valid_position = true;
      }
    }
  }
  
  // If we found a valid position, set it
  if (valid_position) {
    position_ = new_position;
    positioned_ = true;
  } else {
    // Fallback: place at top-left corner if we can't find a good spot
    position_ = Point(0, 0);
    positioned_ = true;
  }
}

void Food::Consume() {
  // Reset positioned flag to indicate food is consumed
  positioned_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsPositioned() const {
  return positioned_;
}