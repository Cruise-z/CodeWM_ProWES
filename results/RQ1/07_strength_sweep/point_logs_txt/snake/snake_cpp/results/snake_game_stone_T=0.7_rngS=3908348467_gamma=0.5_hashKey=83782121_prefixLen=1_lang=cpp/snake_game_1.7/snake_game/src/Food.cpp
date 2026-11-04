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
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      active_(false) {}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a new location within the game boundaries.
 */
void Food::generate() {
  // Generate a random position between (0,0) and (9,9)
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 9);
  static std::uniform_int_distribution<> dis_y(0, 9);
  
  position_ = {dis_x(gen), dis_y(gen)};
  active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 */
void Food::consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return bool True if the food exists, false otherwise
 */
bool Food::is_active() const {
  return active_;
}