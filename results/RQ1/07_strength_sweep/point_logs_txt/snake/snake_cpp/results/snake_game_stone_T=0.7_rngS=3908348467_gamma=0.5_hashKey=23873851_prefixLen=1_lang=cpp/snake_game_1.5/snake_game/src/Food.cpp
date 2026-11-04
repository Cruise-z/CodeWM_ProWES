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
 * Initializes the food with a default position and marks it as available.
 */
Food::Food() : x_(0), y_(0), available_(false) {
  // Generate initial food position
  generate();
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Updates the food's position to a new random location on the game map.
 * The position is guaranteed to be within the map boundaries.
 */
void Food::generate() {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
  
  // Generate random coordinates
  x_ = dis_x(gen);
  y_ = dis_y(gen);
  
  // Mark food as available
  available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed and prepares for generating new food.
 */
void Food::consume() {
  // Mark food as unavailable
  available_ = false;
}

/**
 * @brief Gets the x-coordinate of the food position.
 * 
 * @return int The x-coordinate of the food position
 */
int Food::get_x() const {
  return x_;
}

/**
 * @brief Gets the y-coordinate of the food position.
 * 
 * @return int The y-coordinate of the food position
 */
int Food::get_y() const {
  return y_;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return bool True if food is available, false otherwise
 */
bool Food::is_available() const {
  return available_;
}