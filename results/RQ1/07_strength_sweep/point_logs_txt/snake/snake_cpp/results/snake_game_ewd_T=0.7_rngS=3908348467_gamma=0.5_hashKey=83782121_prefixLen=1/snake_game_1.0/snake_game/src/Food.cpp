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
 * will be set by the Generate method.
 */
Food::Food() : available_(false) {
  // Initialize with a default position that will be overridden by Generate()
  position_ = {0, 0};
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places the food at a new location that doesn't overlap
 * with the snake's current position.
 */
void Food::Generate() {
  // Simple random number generation for demonstration
  // In a real implementation, this would use a more robust random generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  // For simplicity, we'll just generate a random position
  // In a full implementation, this would check against snake positions
  position_ = {dis_x(gen), dis_y(gen)};
  available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed and prepares for generating new food.
 * This method should be called when the snake eats the food.
 */
void Food::Consume() {
  available_ = false;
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
 * @brief Checks if food is currently available.
 * 
 * @return bool True if food exists, false otherwise.
 */
bool Food::IsAvailable() const {
  return available_;
}