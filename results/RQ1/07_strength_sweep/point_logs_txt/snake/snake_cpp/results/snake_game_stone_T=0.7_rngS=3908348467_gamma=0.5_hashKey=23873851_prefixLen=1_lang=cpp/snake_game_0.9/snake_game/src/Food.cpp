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
 * should be set by calling Generate().
 */
Food::Food() : consumed_(false) {
  // Initialize with a default position
  position_ = {0, 0};
}

/**
 * @brief Generates new food at a random location on the map.
 * 
 * This method places the food at a random position that is not occupied
 * by the snake. The exact implementation of random placement is left
 * to the concrete class.
 */
void Food::Generate() {
  // Simple random generation for demonstration
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming 20x20 map
  
  // Generate random position
  position_ = {dis(gen), dis(gen)};
  
  // Mark as not consumed
  consumed_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}

/**
 * @brief Marks the food as consumed.
 * 
 * This method should be called when the snake eats the food.
 */
void Food::Consume() {
  consumed_ = true;
}