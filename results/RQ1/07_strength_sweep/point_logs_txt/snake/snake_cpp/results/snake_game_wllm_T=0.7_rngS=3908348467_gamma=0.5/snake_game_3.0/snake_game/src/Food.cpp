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

Food::Food() : Food(Position(0, 0)) {}

Food::Food(const Position& position)
    : position_(position), is_available_(true) {}

void Food::Generate(const Map& map) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create uniform distributions for x and y coordinates
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate a random position within map boundaries
  Position random_pos(x_dist(gen), y_dist(gen));
  
  // Set the food position to the randomly generated one
  position_ = random_pos;
  
  // Mark food as available
  is_available_ = true;
}

void Food::SetPosition(const Position& position) {
  position_ = position;
  is_available_ = true;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::Consume() {
  if (is_available_) {
    is_available_ = false;
    return true;
  }
  return false;
}

bool Food::IsAvailable() const {
  return is_available_;
}