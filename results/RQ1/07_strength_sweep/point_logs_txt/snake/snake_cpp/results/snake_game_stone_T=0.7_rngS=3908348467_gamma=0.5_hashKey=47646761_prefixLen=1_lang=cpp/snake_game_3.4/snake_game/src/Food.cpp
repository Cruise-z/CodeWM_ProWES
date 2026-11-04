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

Food::Food() : position_({0, 0}) {
  // Constructor initializes food with default position
  // The actual position will be set when Generate() is called
}

void Food::Generate() {
  // Simple random number generation for food position
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
  
  position_ = {dis_x(gen), dis_y(gen)};
}

std::pair<int, int> Food::Consume() {
  // Return the position where food was consumed
  return position_;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}