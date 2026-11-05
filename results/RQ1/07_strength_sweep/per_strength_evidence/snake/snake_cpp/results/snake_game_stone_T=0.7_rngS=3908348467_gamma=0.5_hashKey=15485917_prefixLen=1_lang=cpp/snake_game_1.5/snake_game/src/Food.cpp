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
#include <random>

Food::Food() : position_({0, 0}), is_active_(false) {
  // Initialize food as inactive
}

void Food::Generate(const Map& map) {
  // Generate a random position for food
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate a valid random position
  int x = x_dist(gen);
  int y = y_dist(gen);
  
  // Set the position and activate the food
  position_ = {x, y};
  is_active_ = true;
}

void Food::Consume() {
  // Mark food as inactive when consumed
  is_active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  // Return the current position of the food
  return position_;
}

bool Food::IsActive() const {
  // Return whether the food is currently active/visible
  return is_active_;
}