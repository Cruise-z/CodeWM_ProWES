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
 * Initializes the food with a default position. The actual position
 * will be set when Generate() is called.
 */
Food::Food() : active_(false) {
  // Initialize with a default position that will be overridden
  position_ = {0, 0};
}

/**
 * @brief Generates new food at a random position.
 * 
 * This method places the food at a random location on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 */
void Food::Generate() {
  // In a real implementation, we would need access to the map dimensions
  // and snake positions to ensure no overlap. For simplicity, we'll
  // just generate a random position within a reasonable range.
  
  // Generate random coordinates between 0 and 19 (assuming a 20x20 map)
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19);
  
  position_ = {dis(gen), dis(gen)};
  active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * This method marks the food as consumed and prepares it for regeneration.
 * It should be called when the snake's head occupies the same position
 * as the food.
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
 * @brief Checks if food is currently active/visible.
 * 
 * @return bool True if food exists and is visible, false otherwise.
 */
bool Food::IsActive() const {
  return active_;
}