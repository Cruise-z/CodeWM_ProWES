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
 * @brief Constructs a new Food object.
 * 
 * Initializes the food at a random position.
 */
Food::Food() : is_eaten_(true) {
  // Food is initially not on the map
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(std::int32_t map_width, std::int32_t map_height) {
  // Create random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<std::int32_t> dis_x(0, map_width - 1);
  std::uniform_int_distribution<std::int32_t> dis_y(0, map_height - 1);
  
  // Generate random position
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark food as present on the map
  is_eaten_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed so that a new one can be generated.
 */
void Food::consume() {
  is_eaten_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::vector<std::int32_t> The x,y coordinates of the food.
 */
const std::vector<std::int32_t>& Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if there is currently food on the map.
 * 
 * @return true if food exists, false otherwise.
 */
bool Food::is_eaten() const {
  return is_eaten_;
}