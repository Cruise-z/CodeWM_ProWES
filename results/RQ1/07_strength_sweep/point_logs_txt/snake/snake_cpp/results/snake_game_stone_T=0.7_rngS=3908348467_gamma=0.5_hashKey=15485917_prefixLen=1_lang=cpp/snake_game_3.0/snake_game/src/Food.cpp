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
#include <cstdlib>
#include <ctime>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a specified position.
 * 
 * @param position The initial position of the food.
 */
Food::Food(std::pair<int, int> position)
    : position_(position),
      consumed_(false) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method updates the food's position to a new random location.
 * The actual implementation of randomization would depend on the
 * game's requirements and available random number generators.
 * 
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
void Food::Generate(int map_width, int map_height) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate random position within map boundaries
  int random_x = std::rand() % map_width;
  int random_y = std::rand() % map_height;
  
  position_ = std::make_pair(random_x, random_y);
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After consumption, the food should
 * be regenerated or replaced with a new food item.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return True if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}