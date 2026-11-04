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

Food::Food() : position_({0, 0}) {}

std::pair<int, int> Food::Generate() {
  // Generate a random position within bounds
  // For simplicity, we'll use a fixed range for now
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map size of 20x20
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_.first = dis_x(gen);
  position_.second = dis_y(gen);
  
  return position_;
}

void Food::Consume() {
  // Currently does nothing, but could reset position or generate new food
  // For now, we'll leave the position as is to indicate food was consumed
}