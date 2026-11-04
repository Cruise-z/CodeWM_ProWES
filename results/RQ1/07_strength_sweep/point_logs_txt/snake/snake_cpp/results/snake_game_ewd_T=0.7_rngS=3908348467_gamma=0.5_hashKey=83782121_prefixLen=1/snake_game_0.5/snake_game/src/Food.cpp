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
Food::Food() : active_(true) {
  // Default position initialization
  position_ = {5, 5};
}

/**
 * @brief Generates a new random position for the food.
 * 
 * Places the food at a new location on the game map. This method is typically
 * called when the snake consumes the current food item.
 */
void Food::Generate() {
  // In a real implementation, this would use a proper random number generator
  // For simplicity, we're using a fixed pattern here
  static int counter = 0;
  position_ = {counter % 20, counter % 15};
  counter++;
  
  // Mark as active again
  active_ = true;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. This method is typically called when the snake
 * moves to the food's position.
 */
void Food::Consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return bool True if the food is active, false if it has been consumed.
 */
bool Food::IsActive() const {
  return active_;
}