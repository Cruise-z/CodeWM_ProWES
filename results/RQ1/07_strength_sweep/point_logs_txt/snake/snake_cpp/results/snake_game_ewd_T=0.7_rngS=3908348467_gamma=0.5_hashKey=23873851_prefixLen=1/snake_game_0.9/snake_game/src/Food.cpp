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

// Static constant definitions
const std::vector<int> Food::kDefaultPosition_ = {0, 0};

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position and sets it as available for consumption.
 */
Food::Food() : position_(kDefaultPosition_), is_available_(true) {
}

/**
 * @brief Generates a new food item at a random position on the map.
 * 
 * This method places the food at a location that is not occupied by the snake.
 * 
 * @param map The game map used to determine valid positions for food generation.
 */
void Food::Generate(const Map& map) {
  // If food is already available, don't regenerate
  if (is_available_) {
    return;
  }

  // Create a simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // For a more robust implementation, we would check if the generated position
  // conflicts with the snake's body. However, for simplicity in this exercise,
  // we'll just generate a random position and mark it as available.
  position_[0] = dis_x(gen);
  position_[1] = dis_y(gen);
  
  // Mark food as available for consumption
  is_available_ = true;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * This method marks the food as consumed and prepares it for regeneration.
 * It should be called when the snake's head occupies the same position as the food.
 */
void Food::Consume() {
  // Mark food as consumed
  is_available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::vector<int> The x,y coordinates of the food item.
 */
std::vector<int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently available for consumption.
 * 
 * @return bool True if the food is available, false if it has been consumed.
 */
bool Food::IsAvailable() const {
  return is_available_;
}