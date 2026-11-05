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
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      consumed_(true) {  // Start as consumed so it gets generated on first use
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places the food at a position that is not occupied
 * by the snake's body.
 * 
 * @param snake_positions The current positions of the snake's body segments.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const std::vector<std::vector<std::int32_t>>& snake_positions,
                    std::int32_t map_width,
                    std::int32_t map_height) {
  // If the food is already consumed, we need to generate a new position
  if (!consumed_) {
    return;
  }

  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<std::int32_t> width_dist(0, map_width - 1);
  std::uniform_int_distribution<std::int32_t> height_dist(0, map_height - 1);
  
  // Keep generating positions until we find one not occupied by the snake
  std::vector<std::int32_t> new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = {width_dist(gen), height_dist(gen)};
    
    // Check if this position is occupied by the snake
    valid_position = std::none_of(
        snake_positions.begin(), 
        snake_positions.end(),
        [&new_position](const std::vector<std::int32_t>& pos) {
          return pos[0] == new_position[0] && pos[1] == new_position[1];
        });
  }
  
  // Set the new position and mark as not consumed
  position_ = new_position;
  consumed_ = false;
}

/**
 * @brief Consumes the food, marking it as eaten.
 * 
 * This method is called when the snake head occupies the same position
 * as the food. After consumption, the food should be regenerated.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::vector<std::int32_t> The x and y coordinates of the food.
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