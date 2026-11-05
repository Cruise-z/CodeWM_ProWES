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

Food::Food() : is_available_(false) {
  // Food starts as not available
}

void Food::Generate(const Map& map) {
  // Generate a random position within the map boundaries
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate a valid position
  position_ = {x_dist(gen), y_dist(gen)};
  is_available_ = true;
}

void Food::Consume() {
  // Mark food as consumed
  is_available_ = false;
}

bool Food::IsAvailable() const {
  return is_available_;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}