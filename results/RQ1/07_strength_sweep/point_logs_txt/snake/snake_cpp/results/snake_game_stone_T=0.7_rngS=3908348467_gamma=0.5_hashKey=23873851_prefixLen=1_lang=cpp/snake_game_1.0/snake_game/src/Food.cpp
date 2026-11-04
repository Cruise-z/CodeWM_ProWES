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
 * Initializes the food with a default position or generates a new one.
 */
Food::Food()
    : position_({0, 0}),
      is_available_(false) {
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * This method places the food at a new location, typically avoiding
 * positions occupied by the snake.
 */
void Food::Generate() {
  // In a real implementation, this would generate a position
  // that's not occupied by the snake
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  is_available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed, which typically triggers
 * the generation of a new food item in the next game cycle.
 */
void Food::Consume() {
  is_available_ = false;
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
 * @brief Checks if the food is currently available for consumption.
 * 
 * @return bool True if the food exists and can be consumed, false otherwise.
 */
bool Food::IsAvailable() const {
  return is_available_;
}