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

Food::Food()
    : position_{0, 0},
      active_(false) {}

void Food::Generate(const Map& map) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<> x_dist(0, static_cast<int>(map.GetWidth()) - 1);
  std::uniform_int_distribution<> y_dist(0, static_cast<int>(map.GetHeight()) - 1);
  
  // Generate random position until we find an unoccupied one
  Map::Position new_position;
  do {
    new_position = {x_dist(gen), y_dist(gen)};
  } while (map.IsOccupied(new_position, *this));
  
  // Set the new position and activate the food
  position_ = new_position;
  active_ = true;
}

void Food::Consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

bool Food::IsActive() const {
  return active_;
}

Map::Position Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const Map::Position& position) {
  position_ = position;
}