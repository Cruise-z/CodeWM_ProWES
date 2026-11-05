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

Food::Food() : position_({0, 0}), consumed_(false) {
  // Generate initial food position
  // Note: This is a placeholder implementation
  // In a real game, this might be called during game initialization
}

void Food::Generate(const Map& map) {
  // Reset consumed flag
  consumed_ = false;
  
  // Generate random position within map boundaries
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  position_ = {x_dist(rng_), y_dist(rng_)};
}

Position Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const Position& position) {
  position_ = position;
}

bool Food::IsConsumed() const {
  return consumed_;
}

void Food::Consume() {
  consumed_ = true;
}