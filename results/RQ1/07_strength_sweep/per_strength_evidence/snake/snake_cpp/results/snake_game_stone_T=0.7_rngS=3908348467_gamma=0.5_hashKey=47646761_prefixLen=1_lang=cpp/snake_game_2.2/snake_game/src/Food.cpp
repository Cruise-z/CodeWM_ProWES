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

Food::Food() : position_(0, 0), is_eaten_(true) {
  // Food is initially not active
}

void Food::Generate(const Map& map) {
  // If food is already active, don't regenerate
  if (!is_eaten_) {
    return;
  }

  // Seed random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, static_cast<int>(map.GetWidth()) - 1);
  std::uniform_int_distribution<> dis_y(0, static_cast<int>(map.GetHeight()) - 1);

  // Generate random position within map bounds
  position_ = Point(dis_x(gen), dis_y(gen));
  is_eaten_ = false;
}

void Food::Consume() {
  // Mark food as eaten
  is_eaten_ = true;
}

void Food::SetPosition(const Point& position) {
  position_ = position;
  is_eaten_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsEaten() const {
  return is_eaten_;
}