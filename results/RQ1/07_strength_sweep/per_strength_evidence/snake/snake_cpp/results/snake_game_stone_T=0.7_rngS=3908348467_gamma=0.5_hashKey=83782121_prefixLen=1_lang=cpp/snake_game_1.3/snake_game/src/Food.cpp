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
 * should be set by calling Generate() before using the food.
 */
Food::Food()
    : position_({0, 0}), is_active_(false) {
}

/**
 * @brief Generates new food at a random location.
 * 
 * Places the food at a new random position within the game boundaries.
 * This method should be called when the snake consumes the current food
 * or when initializing the game.
 */
void Food::Generate() {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Generate random x and y coordinates within valid range
  // Assuming a typical game map size, we'll use a range of 0-19 for both axes
  std::uniform_int_distribution<> dis_x(0, 19);
  std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  is_active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed. After calling this method,
 * Generate() should be called to place new food.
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
 * @return true if the food is active and visible on the game map
 * @return false if the food has been consumed
 */
bool Food::IsActive() const {
  return is_active_;
}