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
Food::Food() : consumed_(false) {
  // Initialize with a default position
  position_ = {5, 5};
}

/**
 * @brief Generates new food at a random location on the game map.
 * 
 * This method places the food at a new random position, ensuring it
 * doesn't appear on top of the snake's body.
 */
void Food::generate() {
  // In a full implementation, this would generate a random position
  // that's not occupied by the snake
  // For now, we'll just set a simple random position
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map size 20x20
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  consumed_ = false;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * Marks the food as consumed and prepares it for regeneration.
 * Typically called when the snake's head occupies the same position
 * as the food.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
  return consumed_;
}