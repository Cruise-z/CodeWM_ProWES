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

Food::Food() : position_(Point(0, 0)) {}

Food::Food(const Map& map) {
  Generate(map);
}

void Food::Generate(const Map& map) {
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate a random position within the map bounds
  position_ = Point(x_dist(gen), y_dist(gen));
}

void Food::Consume() {
  // Reset food position when consumed
  // Note: In a real implementation, this might be handled differently
  position_ = Point(-1, -1);  // Mark as invalid position
}

const Point& Food::GetPosition() const {
  return position_;
}

void Food::SetPosition(const Point& position) {
  position_ = position;
}