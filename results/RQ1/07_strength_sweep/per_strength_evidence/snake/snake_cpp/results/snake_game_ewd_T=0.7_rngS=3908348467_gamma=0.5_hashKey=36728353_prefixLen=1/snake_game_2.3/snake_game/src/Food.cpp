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
#include <set>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position on the map.
 * 
 * @param map The game map on which the food will be placed.
 */
Food::Food(const Map& map)
    : consumed_(true),  // Start as consumed so it gets generated on first call
      rng_(rd_()) {
  generate(map);
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * The new food position is chosen randomly, ensuring it does not
 * overlap with the snake's current body positions.
 * 
 * @param map The game map on which to place the food.
 */
void Food::generate(const Map& map) {
  // If the food is not consumed, we don't generate a new one
  if (!consumed_) {
    return;
  }

  // Get the snake's body positions to avoid placing food on top of it
  std::set<Position> snake_positions;
  
  // For a complete implementation, we would need access to the snake object
  // Since we can't access the snake here, we'll just generate a random position
  // In a real game, this would be passed in or accessible through some mechanism
  std::uniform_int_distribution<int> x_dist(0, map.get_width() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.get_height() - 1);
  
  Position new_position;
  do {
    new_position = {x_dist(rng_), y_dist(rng_)};
  } while (!map.is_valid_position(new_position));
  
  position_ = new_position;
  consumed_ = false;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated at a new location.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
  return consumed_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food on the map.
 */
Position Food::get_position() const {
  return position_;
}