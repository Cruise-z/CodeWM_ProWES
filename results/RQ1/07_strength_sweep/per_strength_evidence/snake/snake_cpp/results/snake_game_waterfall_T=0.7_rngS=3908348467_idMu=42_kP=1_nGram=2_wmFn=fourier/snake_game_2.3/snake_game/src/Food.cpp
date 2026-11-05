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

/**
 * @brief Construct a new Food object.
 *
 * Initializes the food with a default position.
 */
Food::Food() : position_({-1, -1}), active_(false) {}

/**
 * @brief Generate a new food item at a random position.
 *
 * Places the food at a new location within the game map boundaries.
 * 
 * @param max_x Maximum x coordinate for food placement.
 * @param max_y Maximum y coordinate for food placement.
 */
void Food::Generate(int max_x, int max_y) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, max_x);
  std::uniform_int_distribution<> dis_y(0, max_y);
  
  // Generate random position
  position_ = {dis_x(gen), dis_y(gen)};
  active_ = true;
}

/**
 * @brief Consume the current food item.
 *
 * Marks the food as consumed, typically called when the snake eats it.
 */
void Food::Consume() {
  active_ = false;
}

/**
 * @brief Get the current position of the food.
 *
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Check if the food is currently active (not consumed).
 *
 * @return true if the food is active, false otherwise.
 */
bool Food::IsActive() const {
  return active_;
}