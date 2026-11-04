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
Food::Food() : is_active_(true) {
  // Initialize with a default position
  position_ = {5, 5};
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * This method places the food at a new location, typically after
 * it has been consumed by the snake.
 */
void Food::Generate() {
  // Simple random generation - in a real game this might be more sophisticated
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  is_active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as eaten and prepares for generating a new one.
 * Typically called when the snake's head occupies the same position
 * as the food.
 */
void Food::Consume() {
  is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The current position of the food item
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return true if the food exists and hasn't been consumed yet
 * @return false if the food has been consumed
 */
bool Food::IsActive() const {
  return is_active_;
}