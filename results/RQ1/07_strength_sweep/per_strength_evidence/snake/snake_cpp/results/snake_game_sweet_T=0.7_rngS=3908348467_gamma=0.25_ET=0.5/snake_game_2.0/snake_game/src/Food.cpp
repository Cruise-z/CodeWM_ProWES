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
    : position_({0, 0}) {}

Position Food::Generate() {
  // Simple random generation for demonstration
  // In a real implementation, this might use a more sophisticated algorithm
  // or take map boundaries into account
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_.x = dis_x(gen);
  position_.y = dis_y(gen);
  
  return position_;
}

Position Food::Consume() {
  // Return the position of the food before consuming it
  Position consumed_position = position_;
  
  // Mark food as consumed by setting to invalid position
  // In a real implementation, this might trigger regeneration
  position_.x = -1;
  position_.y = -1;
  
  return consumed_position;
}

Position Food::GetPosition() const {
  return position_;
}