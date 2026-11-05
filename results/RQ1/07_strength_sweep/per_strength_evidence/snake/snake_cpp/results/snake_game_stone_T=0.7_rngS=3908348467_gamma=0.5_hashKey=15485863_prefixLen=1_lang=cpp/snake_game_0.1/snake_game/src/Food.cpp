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

Food::Food() : active_(false) {
  // Default constructor initializes food as inactive
}

void Food::Generate(const Map& map) {
  if (active_) {
    // Food already exists, no need to generate again
    return;
  }

  // Create random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate random position until we find an unoccupied spot
  std::pair<int, int> position;
  bool valid_position = false;
  
  do {
    position = {dis_x(gen), dis_y(gen)};
    // In a real implementation, we would check if position is occupied by snake
    // For now, we'll assume the position is valid
    valid_position = true;
  } while (!valid_position);
  
  position_ = position;
  active_ = true;
}

void Food::Consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return active_;
}