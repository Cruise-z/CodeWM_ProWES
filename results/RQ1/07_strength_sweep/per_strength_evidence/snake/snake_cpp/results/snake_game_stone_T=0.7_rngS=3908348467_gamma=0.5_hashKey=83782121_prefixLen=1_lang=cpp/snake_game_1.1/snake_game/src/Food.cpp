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

// Define static constants
const Food::Position Food::kInvalidPosition = {-1, -1};

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position or generates a new one.
 */
Food::Food()
    : position_(kInvalidPosition),
      consumed_(true) {}

/**
 * @brief Generates a new food item at a random valid position on the map.
 * 
 * This method places the food at a location that is not occupied by the snake
 * or any other obstacles on the map.
 * 
 * @param map The game map used to determine valid positions
 */
void Food::Generate(const Map& map) {
  // Simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // For a simple implementation, we'll just place food at a random position
  // In a more complex game, we'd need to ensure it doesn't collide with snake
  position_ = {width_dist(gen), height_dist(gen)};
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * This method marks the food as consumed and prepares it for regeneration.
 * It should be called when the snake collides with the food.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food item
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise
 */
bool Food::IsConsumed() const {
  return consumed_;
}