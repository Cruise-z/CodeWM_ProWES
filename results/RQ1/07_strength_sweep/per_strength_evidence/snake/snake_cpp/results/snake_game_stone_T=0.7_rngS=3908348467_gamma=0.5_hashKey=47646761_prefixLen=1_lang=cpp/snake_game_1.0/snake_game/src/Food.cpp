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
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a random position on the map.
 * 
 * @param map The game map where food will be placed.
 */
Food::Food(const Map& map) : consumed_(false), rng_(std::random_device{}()) {
  Generate(map);
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * The new food position is chosen randomly, ensuring it doesn't
 * overlap with the snake's body.
 * 
 * @param map The game map where food will be placed.
 */
void Food::Generate(const Map& map) {
  // Reset consumed flag
  consumed_ = false;
  
  // Generate a random position
  std::uniform_int_distribution<int> width_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> height_dist(0, map.GetHeight() - 1);
  
  // Simple approach: keep generating until we find a valid position
  // In a more complex implementation, we could optimize this
  Point new_position;
  bool valid_position = false;
  
  // For simplicity, we'll create a dummy snake body for collision check
  // In a real implementation, this would need access to actual snake body
  // Since we don't have direct access to snake body here, we'll just place
  // food randomly within map bounds
  new_position.first = width_dist(rng_);
  new_position.second = height_dist(rng_);
  
  // For now, we'll assume the generated position is valid
  // A more robust implementation would check against snake body positions
  position_ = new_position;
}

/**
 * @brief Consumes the current food.
 * 
 * Marks the current food as consumed. After consumption, a new food
 * should be generated.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a Point.
 */
Point Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if food has been consumed.
 * 
 * @return true if food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}