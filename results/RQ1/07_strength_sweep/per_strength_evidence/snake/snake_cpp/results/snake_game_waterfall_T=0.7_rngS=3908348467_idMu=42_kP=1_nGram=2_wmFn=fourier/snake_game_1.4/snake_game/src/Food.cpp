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
    : position_(position), is_active_(true) {}

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate a random position within map bounds
  position_ = Position(dis_x(gen), dis_y(gen));
  is_active_ = true;
}

void Food::Consume() {
  is_active_ = false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return is_active_;
}

void Food::SetPosition(const Position& position) {
  position_ = position;
}