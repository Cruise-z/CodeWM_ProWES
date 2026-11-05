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
 * Initializes the food with a default invalid position.
 */
Food::Food() : position_({-1, -1}) {}

/**
 * @brief Get the current position of the food.
 *
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Generate new food at a random valid position.
 *
 * @param max_x Maximum x coordinate for food placement.
 * @param max_y Maximum y coordinate for food placement.
 */
void Food::Generate(int max_x, int max_y) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create a uniform distribution for x and y coordinates
  std::uniform_int_distribution<> x_dist(0, max_x);
  std::uniform_int_distribution<> y_dist(0, max_y);
  
  // Generate random coordinates
  position_ = {x_dist(gen), y_dist(gen)};
}

/**
 * @brief Consume the food.
 *
 * Marks the food as consumed by setting its position to invalid.
 */
void Food::Consume() {
  position_ = {-1, -1};
}