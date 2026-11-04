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
#include <cassert>

// Initialize static member
std::mt19937 Food::rng_(std::random_device{}());

Food::Food() : position_({0, 0}), is_eaten_(true) {}

void Food::Generate(const Map& map) {
  // Generate a random position within the map boundaries
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  // Generate a new position until we find one that's not occupied by the snake
  // For simplicity in this basic implementation, we'll just generate a valid position
  position_ = {x_dist(rng_), y_dist(rng_)};
  is_eaten_ = false;
}

void Food::Consume() {
  is_eaten_ = true;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsEaten() const {
  return is_eaten_;
}