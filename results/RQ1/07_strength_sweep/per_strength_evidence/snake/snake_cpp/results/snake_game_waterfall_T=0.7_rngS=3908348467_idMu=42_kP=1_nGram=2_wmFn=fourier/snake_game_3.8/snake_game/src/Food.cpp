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

// Default constructor
Food::Food() : position_(0, 0), is_eaten_(true) {}

// Constructor with map reference
Food::Food(const Map& map) : position_(0, 0), is_eaten_(true) {
  Generate(map);
}

// Generate food at a random position within the map
void Food::Generate(const Map& map) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create distributions for x and y coordinates
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate random coordinates
  position_ = Point(x_dist(gen), y_dist(gen));
  
  // Mark food as not eaten
  is_eaten_ = false;
}

// Consume the food (e.g., when snake eats it)
void Food::Consume() {
  is_eaten_ = true;
}

// Get the current position of the food
const Point& Food::GetPosition() const {
  return position_;
}

// Check if food is currently active/visible
bool Food::IsEaten() const {
  return is_eaten_;
}