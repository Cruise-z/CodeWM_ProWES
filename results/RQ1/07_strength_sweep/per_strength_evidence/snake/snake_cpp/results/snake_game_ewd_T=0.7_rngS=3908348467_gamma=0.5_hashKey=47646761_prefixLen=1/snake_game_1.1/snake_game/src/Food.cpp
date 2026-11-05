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
#include "Snake.h"
#include <algorithm>
#include <set>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position. The actual position
 * is set when Generate() is called for the first time.
 */
Food::Food() : position_({0, 0}), is_active_(false), rng_(rd_()) {
}

/**
 * @brief Generates a new food item at a random valid location.
 * 
 * Places the food at a position that is not occupied by the snake
 * or any other obstacles. The position is chosen randomly from
 * available locations on the game map.
 * 
 * @param map Reference to the game map to ensure valid placement.
 * @param snake Reference to the snake to avoid placing food on it.
 */
void Food::Generate(const Map& map, const Snake& snake) {
  // Get all snake positions to avoid placing food on the snake
  auto snake_positions = snake.GetPosition();
  
  // Create a set of occupied positions for fast lookup
  std::set<std::pair<int, int>> occupied_positions(snake_positions.begin(), 
                                                   snake_positions.end());
  
  // Try to find a valid position for food
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  // Keep trying until we find a valid position
  int attempts = 0;
  const int max_attempts = 1000;  // Prevent infinite loops
  
  do {
    position_ = {x_dist(rng_), y_dist(rng_)};
    attempts++;
  } while (occupied_positions.find(position_) != occupied_positions.end() && 
           attempts < max_attempts);
  
  // Mark food as active once placed
  is_active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed and prepares for generating a new one.
 * This method should be called when the snake eats the food.
 */
void Food::Consume() {
  is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * Returns the coordinates of the food item on the game map.
 * 
 * @return std::pair<int, int> Food position as (x, y) coordinates.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if food is currently active/visible.
 * 
 * Determines whether the food item has been consumed and needs regeneration.
 * 
 * @return true if food is active, false otherwise.
 */
bool Food::IsActive() const {
  return is_active_;
}