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

Food::Food() : position_(0, 0), consumed_(true) {}

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate a random position until we find one that's not occupied
  Point new_position;
  do {
    new_position = Point(dis_x(gen), dis_y(gen));
  } while (map.IsOccupiedBySnake(new_position, *this));
  
  position_ = new_position;
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

void Food::SetPosition(const Point& position) {
  position_ = position;
  consumed_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}