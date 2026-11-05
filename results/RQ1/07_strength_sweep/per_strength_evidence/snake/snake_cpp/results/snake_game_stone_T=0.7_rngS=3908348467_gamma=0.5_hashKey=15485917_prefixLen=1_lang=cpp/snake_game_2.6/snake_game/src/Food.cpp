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
 * Initializes the food with a random position on the game map.
 * 
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
Food::Food(std::int32_t map_width, std::int32_t map_height)
    : consumed_(false),
      rng_(std::random_device{}()) {
  // Initialize with a random position
  generate({}, map_width, map_height);
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a random location on the game map, ensuring it
 * does not appear on top of the snake's body.
 * 
 * @param snake_positions Vector of current snake positions to avoid.
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
void Food::generate(const std::vector<std::vector<std::int32_t>>& snake_positions,
                    std::int32_t map_width,
                    std::int32_t map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Reset consumed flag
  consumed_ = false;
  
  // Generate random position until we find one not occupied by snake
  std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
  std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
  
  bool valid_position = false;
  while (!valid_position) {
    // Generate random coordinates
    position_[0] = x_dist(rng_);
    position_[1] = y_dist(rng_);
    
    // Check if this position is already occupied by snake
    valid_position = std::none_of(
        snake_positions.begin(),
        snake_positions.end(),
        [this](const std::vector<std::int32_t>& pos) {
          return pos[0] == position_[0] && pos[1] == position_[1];
        });
  }
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return const std::vector<std::int32_t>& Reference to the food position vector.
 */
const std::vector<std::int32_t>& Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
  return consumed_;
}

/**
 * @brief Marks the food as consumed.
 * 
 * This method is called when the snake eats the food.
 */
void Food::consume() {
  consumed_ = true;
}