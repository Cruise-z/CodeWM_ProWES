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
#include <random>

Food::Food() : is_available_(false) {
  // Initialize random number generator
  rng_.seed(std::random_device{}());
}

void Food::Generate(const Map& map) {
  if (!is_available_) {
    // Generate a random position within the map bounds
    std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
    
    // Create a new position
    position_ = Position(x_dist(rng_), y_dist(rng_));
    
    // Mark food as available
    is_available_ = true;
  }
}

void Food::Consume() {
  // Mark food as unavailable when consumed
  is_available_ = false;
}

Position Food::GetPosition() const {
  // Return the current position of the food
  return position_;
}

bool Food::IsAvailable() const {
  // Return whether food is currently available
  return is_available_;
}