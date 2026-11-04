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

Food::Food(std::pair<int, int> position)
    : position_(position), is_active_(true) {}

void Food::Generate(int map_width, int map_height) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<> x_dist(0, map_width - 1);
  std::uniform_int_distribution<> y_dist(0, map_height - 1);
  
  // Generate new random position
  position_ = std::make_pair(x_dist(gen), y_dist(gen));
  
  // Mark food as active
  is_active_ = true;
}

void Food::Consume() {
  // Mark food as inactive when consumed
  is_active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return is_active_;
}