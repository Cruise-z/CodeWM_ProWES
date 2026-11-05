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

Food::Food() : position_{0, 0}, active_(false) {}

void Food::generate(const Map& map) {
  // Generate a random position within the map boundaries
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.getWidth() - 1);
  std::uniform_int_distribution<> height_dist(0, map.getHeight() - 1);
  
  position_ = {width_dist(gen), height_dist(gen)};
  active_ = true;
}

void Food::consume() {
  active_ = false;
}

Food::Position Food::getPosition() const {
  return position_;
}

bool Food::isActive() const {
  return active_;
}

void Food::setPosition(const Position& position) {
  position_ = position;
}