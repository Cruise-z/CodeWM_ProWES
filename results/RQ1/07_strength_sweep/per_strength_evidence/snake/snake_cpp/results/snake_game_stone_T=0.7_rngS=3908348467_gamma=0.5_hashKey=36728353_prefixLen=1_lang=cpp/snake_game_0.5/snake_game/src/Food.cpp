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

Food::Food() : position_({0, 0}), is_alive_(false) {}

void Food::Generate(const Map& map) {
  // Generate a random position within the map boundaries
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // Generate random coordinates
  int x = width_dist(gen);
  int y = height_dist(gen);
  
  // Set the food position
  position_ = {x, y};
  
  // Mark food as alive
  is_alive_ = true;
}

void Food::Consume() {
  // Mark food as consumed
  is_alive_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsAlive() const {
  return is_alive_;
}