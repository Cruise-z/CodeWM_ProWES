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
    : x_(0),
      y_(0),
      consumed_(true) {
  // Food is initially marked as consumed so it will be generated on first use
}

void Food::generate(const Map& map) {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create distribution for valid positions
  std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
  
  // Generate random position until we find a valid one
  // In a real implementation, this would check against snake positions
  x_ = dis_x(gen);
  y_ = dis_y(gen);
  
  // Mark as not consumed
  consumed_ = false;
}

void Food::consume() {
  // Mark food as consumed
  consumed_ = true;
}

bool Food::isConsumed() const {
  // Return whether food has been consumed
  return consumed_;
}

int Food::getX() const {
  // Return the current x-coordinate of the food
  return x_;
}

int Food::getY() const {
  // Return the current y-coordinate of the food
  return y_;
}