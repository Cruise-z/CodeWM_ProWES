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
 * @brief Construct a new Food object.
 * 
 * Initializes the food at a random position on the map.
 */
Food::Food()
    : position_(0, 0),
      consumed_(true) {  // Start as consumed so it gets generated on first use
  generate();
}

/**
 * @brief Generate new food at a random position.
 * 
 * Places the food at a new random location on the game map.
 * This method is typically called when the snake consumes the current food.
 */
void Food::generate() {
  // Simple random number generation for demonstration
  // In a real implementation, this might use a more sophisticated RNG
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_.first = dis_x(gen);
  position_.second = dis_y(gen);
  consumed_ = false;
}

/**
 * @brief Consume the current food.
 * 
 * Marks the current food as consumed. After calling this method,
 * the next call to generate() will place new food.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Get the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
  return position_;
}

/**
 * @brief Check if food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
  return consumed_;
}