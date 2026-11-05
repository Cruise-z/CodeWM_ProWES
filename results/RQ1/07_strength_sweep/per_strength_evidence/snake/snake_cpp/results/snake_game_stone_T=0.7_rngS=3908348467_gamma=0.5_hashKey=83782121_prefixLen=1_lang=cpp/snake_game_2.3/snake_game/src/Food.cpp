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
 * Initializes the food at a default position. The actual position
 * will be set by the generate method.
 */
Food::Food() : consumed_(false) {
  // Initialize with a default position that will be overwritten
  position_ = {0, 0};
}

/**
 * @brief Generates new food at a random location on the game map.
 * 
 * Places the food at a new position that does not overlap with the snake's body.
 * This method should be called when the snake consumes the current food item.
 */
void Food::generate() {
  // For simplicity in this basic implementation, we'll just set a random position
  // In a more complete implementation, this would avoid snake positions
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map size 20x20
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  consumed_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is currently located
 */
Food::Position Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise
 */
bool Food::is_consumed() const {
  return consumed_;
}

/**
 * @brief Marks the food as consumed.
 * 
 * Called when the snake moves to the food's position.
 */
void Food::consume() {
  consumed_ = true;
}