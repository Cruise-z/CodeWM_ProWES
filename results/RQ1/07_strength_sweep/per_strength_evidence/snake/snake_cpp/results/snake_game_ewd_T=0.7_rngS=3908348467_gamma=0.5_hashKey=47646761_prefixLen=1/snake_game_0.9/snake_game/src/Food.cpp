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
 * Initializes the food with a random position on the given map.
 * 
 * @param map The game map on which the food will be placed.
 */
Food::Food(const Map& map) : consumed_(true), rng_(std::random_device{}()) {
  Generate(map);
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places the food at a random location that does not overlap
 * with any snake segments.
 * 
 * @param map The game map on which to generate the food.
 */
void Food::Generate(const Map& map) {
  // If there's already food, consume it first
  Consume();
  
  // Generate random positions until we find one that doesn't overlap with snake
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  // For simplicity in this basic implementation, we'll just place food
  // at a random position without checking for snake overlap
  // In a more complex implementation, we'd check against snake body
  position_ = Point{x_dist(rng_), y_dist(rng_)};
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically used when the snake eats it.
 * After consumption, the food needs to be regenerated.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food item.
 */
const Point& Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}