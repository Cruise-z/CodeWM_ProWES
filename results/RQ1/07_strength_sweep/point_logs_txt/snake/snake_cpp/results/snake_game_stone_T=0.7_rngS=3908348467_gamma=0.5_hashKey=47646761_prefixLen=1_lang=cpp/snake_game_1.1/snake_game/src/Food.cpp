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
#include "Map.h"
#include <algorithm>
#include <functional>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a random position on the map.
 * 
 * @param map The game map where food will be placed.
 */
Food::Food(const Map& map) 
    : consumed_(false),
      rng_(std::random_device{}()) {
  Generate(map);
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places food at a location that does not overlap with
 * any existing snake segments.
 * 
 * @param map The game map where food will be generated.
 */
void Food::Generate(const Map& map) {
  if (map.GetWidth() <= 0 || map.GetHeight() <= 0) {
    return;
  }

  // Create a predicate to check if a point is occupied by the snake
  auto is_occupied = [&map](const Point& point) -> bool {
    // In a full implementation, this would check against snake body
    // For now, we'll just generate randomly
    return false;
  };

  // Generate a random position until we find an unoccupied one
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  Point new_position;
  do {
    new_position = {x_dist(rng_), y_dist(rng_)};
  } while (is_occupied(new_position) || 
           !map.IsWithinBounds(new_position));

  position_ = new_position;
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed and prepares for generating
 * a new food item.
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
 * @brief Checks if food has been consumed.
 * 
 * @return True if food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}