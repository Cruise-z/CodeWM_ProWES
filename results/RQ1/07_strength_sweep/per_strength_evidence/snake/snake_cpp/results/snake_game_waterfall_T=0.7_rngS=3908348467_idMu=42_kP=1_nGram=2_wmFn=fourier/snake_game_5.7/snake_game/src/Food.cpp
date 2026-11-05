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

Food::Food() : is_active_(false) {}

void Food::Generate(const Map& map) {
  // Generate a random position within the map bounds
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  position_.x = x_dist(gen);
  position_.y = y_dist(gen);
  
  // Mark food as active
  is_active_ = true;
}

bool Food::Consume() {
  // Only consume if food is active
  if (is_active_) {
    is_active_ = false;
    return true;
  }
  return false;
}

Position Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(int x, int y) {
  position_.x = x;
  position_.y = y;
}