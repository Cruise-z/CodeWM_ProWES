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
 * Initializes the food with a default position or generates the first piece
 * of food on the game map.
 */
Food::Food() : available_(false) {
  // Food starts as unavailable until generated
  position_ = {-1, -1};  // Invalid position until generated
}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food at a location that is not occupied by the snake's body.
 * 
 * @param map Reference to the game map to determine valid positions.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::Generate(const Map& map, const Snake& snake) {
  // Create a random number generator
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // Keep generating positions until we find one that's not occupied by snake
  std::vector<int> new_position;
  bool valid_position = false;
  
  do {
    new_position = {width_dist(gen), height_dist(gen)};
    
    // Check if the position is valid (within bounds)
    valid_position = map.IsValidPosition(new_position);
    
    // Check if the position is not occupied by snake
    if (valid_position) {
      // Check against snake body
      for (const auto& segment : snake.GetHeadPosition()) {
        if (segment[0] == new_position[0] && segment[1] == new_position[1]) {
          valid_position = false;
          break;
        }
      }
    }
  } while (!valid_position);
  
  // Set the new position and mark as available
  position_ = new_position;
  available_ = true;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * Marks the food as consumed and prepares for generating new food.
 * This method is typically called when the snake's head occupies the same
 * position as the food.
 */
void Food::Consume() {
  // Mark food as consumed
  available_ = false;
  // Reset position to invalid state
  position_ = {-1, -1};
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
 * @brief Checks if food is currently available (not consumed).
 * 
 * @return bool True if food exists and hasn't been consumed, false otherwise.
 */
bool Food::IsAvailable() const {
  return available_;
}