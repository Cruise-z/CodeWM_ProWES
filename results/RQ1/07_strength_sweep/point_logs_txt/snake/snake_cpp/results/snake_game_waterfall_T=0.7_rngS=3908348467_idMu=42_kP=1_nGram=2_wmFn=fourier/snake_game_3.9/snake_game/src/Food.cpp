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
#include "Map.h"
#include <random>

Food::Food() : is_available_(false) {}

void Food::Generate(const Map& map) {
  // Generate a random position within the map bounds
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.GetDimensions().first - 1);
  std::uniform_int_distribution<> height_dist(0, map.GetDimensions().second - 1);
  
  position_ = std::make_pair(width_dist(gen), height_dist(gen));
  is_available_ = true;
}

bool Food::Consume() {
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  return false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}